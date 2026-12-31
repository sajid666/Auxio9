/*
 * Copyright (c) 2026 Auxio Project
 * SongSortDateTest.kt is part of Auxio.
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 */

package org.oxycblt.auxio.list.sort

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test
import org.oxycblt.musikr.tag.Date

class SongSortDateTest {
    @Test
    fun songDateTakesPrecedenceOverAlbumRange() {
        val songDate = requireNotNull(Date.from(2004))
        val albumDates =
            Date.Range(
                requireNotNull(Date.from(1998)),
                requireNotNull(Date.from(2008)),
            )

        assertEquals(songDate, songSortDate(songDate, albumDates))
    }

    @Test
    fun missingSongDateFallsBackToEarliestAlbumDate() {
        val albumDate = requireNotNull(Date.from(1998))
        val albumDates =
            Date.Range(
                albumDate,
                requireNotNull(Date.from(2008)),
            )

        assertEquals(albumDate, songSortDate(null, albumDates))
    }

    @Test
    fun missingSongAndAlbumDatesRemainUnsortedByDate() {
        assertNull(songSortDate(null, null))
    }
}

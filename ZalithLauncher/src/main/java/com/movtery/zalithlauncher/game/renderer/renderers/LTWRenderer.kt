/*
 * Zalith Launcher 2
 * Copyright (C) 2026 Zalith Launcher contributors
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.
 * See the GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/gpl-3.0.txt>.
 */

package com.movtery.zalithlauncher.game.renderer.renderers

import com.movtery.zalithlauncher.game.renderer.RendererInterface

/**
 * Large Thin Wrapper: exposes desktop OpenGL functionality through an OpenGL ES 3 context.
 * The native library is built from the pinned LTW source submodule.
 */
object LTWRenderer : RendererInterface {
    override fun getRendererId(): String = "opengles3_ltw"

    override fun getUniqueIdentifier(): String = "6a4a52d3-1e5f-4ca1-9279-5b3f84cd20e8"

    override fun getRendererName(): String = "LTW (Large Thin Wrapper)"

    override fun getRendererSummary(): String =
        "OpenGL 3.3 compatibility wrapper over OpenGL ES 3"

    override fun getRendererEnv(): Lazy<Map<String, String>> = lazy {
        mapOf(
            // Route EGL entry points through LTW so it can track the current context
            // and apply its OpenGL ES 3 config translation.
            "LIBGL_GLES" to "libltw.so"
        )
    }

    override fun getDlopenLibrary(): Lazy<List<String>> = lazy { emptyList() }

    override fun getRendererLibrary(): String = "libltw.so"
}

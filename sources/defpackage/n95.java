package defpackage;

import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
public interface n95 {
    u95 B(int i, int i2, int i3);

    EGLSurface D(EGLContext eGLContext, EGLDisplay eGLDisplay);

    void N(EGLDisplay eGLDisplay);

    EGLContext n(EGLDisplay eGLDisplay, int i, int[] iArr);

    EGLSurface s(EGLDisplay eGLDisplay, Object obj, int i, boolean z);
}

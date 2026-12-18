package defpackage;

import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
public interface e85 {
    void A(EGLDisplay eGLDisplay);

    EGLContext b(EGLDisplay eGLDisplay, int i, int[] iArr);

    EGLSurface h(EGLDisplay eGLDisplay, Object obj, int i, boolean z);

    l85 w(int i, int i2, int i3);

    EGLSurface z(EGLContext eGLContext, EGLDisplay eGLDisplay);
}

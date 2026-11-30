package defpackage;

import android.opengl.EGL14;
import android.opengl.EGLDisplay;
public abstract class lqe {
    public static void a(String str, boolean z) {
        if (z) {
            return;
        }
        mp5 mp5Var = op5.b;
        throw new dz4(str, rb9.e);
    }

    public static boolean b(String str) {
        EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
        a("No EGL display.", !eglGetDisplay.equals(EGL14.EGL_NO_DISPLAY));
        a("Error in eglInitialize.", EGL14.eglInitialize(eglGetDisplay, new int[1], 0, new int[1], 0));
        int eglGetError = EGL14.eglGetError();
        if (eglGetError == 12288) {
            String eglQueryString = EGL14.eglQueryString(eglGetDisplay, 12373);
            if (eglQueryString == null || !eglQueryString.contains(str)) {
                return false;
            }
            return true;
        }
        throw new dz4("Error in getDefaultEglDisplay, error code: 0x" + Integer.toHexString(eglGetError), op5.u(Integer.valueOf(eglGetError)));
    }
}

package defpackage;

import android.opengl.EGL14;
import android.opengl.EGLDisplay;
public abstract class cze {
    public static void a(String str, boolean z) {
        if (z) {
            return;
        }
        xu5 xu5Var = zu5.b;
        throw new y35(str, ji9.e);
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
        throw new y35("Error in getDefaultEglDisplay, error code: 0x" + Integer.toHexString(eglGetError), zu5.u(Integer.valueOf(eglGetError)));
    }
}

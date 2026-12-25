package defpackage;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.GLES30;
import android.opengl.GLU;
import android.opengl.Matrix;
import android.os.Build;
import java.util.Arrays;
public abstract class i1e {
    public static final int[] a = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12326, 0, 12344};
    public static final int[] b = {12352, 4, 12324, 10, 12323, 10, 12322, 10, 12321, 2, 12325, 0, 12326, 0, 12344};
    public static final int[] c = {12445, 13120, 12344, 12344};
    public static final int[] d = {12445, 13632, 12344, 12344};
    public static final int[] e = {12344};

    public static void a(int i, int i2) {
        boolean z = true;
        int[] iArr = new int[1];
        GLES20.glGetIntegerv(3379, iArr, 0);
        int i3 = iArr[0];
        if (i3 <= 0) {
            z = false;
        }
        tjf.p("Create a OpenGL context first or run the GL methods on an OpenGL thread.", z);
        if (i >= 0 && i2 >= 0) {
            if (i <= i3 && i2 <= i3) {
                return;
            }
            throw new u95(bxb.i(i3, "width or height is greater than GL_MAX_TEXTURE_SIZE "));
        }
        throw new u95("width or height is less than 0");
    }

    public static void b(int i, int i2, int i3) {
        GLES20.glBindTexture(i, i2);
        d();
        GLES20.glTexParameteri(i, 10240, i3);
        d();
        GLES20.glTexParameteri(i, 10241, i3);
        d();
        GLES20.glTexParameteri(i, 10242, 33071);
        d();
        GLES20.glTexParameteri(i, 10243, 33071);
        d();
    }

    public static void c(String str) {
        int eglGetError = EGL14.eglGetError();
        if (eglGetError == 12288) {
            return;
        }
        StringBuilder l = y50.l(str, ", error code: 0x");
        l.append(Integer.toHexString(eglGetError));
        throw new u95(l.toString(), x06.u(Integer.valueOf(eglGetError)));
    }

    public static void d() {
        StringBuilder sb = new StringBuilder();
        fle.b(4, "initialCapacity");
        Object[] objArr = new Object[4];
        boolean z = false;
        int i = 0;
        while (true) {
            int glGetError = GLES20.glGetError();
            if (glGetError == 0) {
                break;
            }
            if (z) {
                sb.append('\n');
            }
            String gluErrorString = GLU.gluErrorString(glGetError);
            if (gluErrorString == null) {
                gluErrorString = "error code: 0x" + Integer.toHexString(glGetError);
            }
            sb.append("glError: ");
            sb.append(gluErrorString);
            Integer valueOf = Integer.valueOf(glGetError);
            int i2 = i + 1;
            int b2 = r06.b(objArr.length, i2);
            if (b2 > objArr.length) {
                objArr = Arrays.copyOf(objArr, b2);
            }
            objArr[i] = valueOf;
            z = true;
            i = i2;
        }
        if (!z) {
            return;
        }
        throw new u95(sb.toString(), x06.o(i, objArr));
    }

    public static void e(String str, boolean z) {
        if (z) {
            return;
        }
        throw new u95(str);
    }

    public static void f() {
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClearDepthf(1.0f);
        GLES20.glClear(16640);
        d();
    }

    public static float[] g() {
        float[] fArr = new float[16];
        Matrix.setIdentityM(fArr, 0);
        return fArr;
    }

    public static EGLContext h(EGLContext eGLContext, EGLDisplay eGLDisplay, int i, int[] iArr) {
        boolean z;
        boolean z2 = true;
        if (!Arrays.equals(iArr, a) && !Arrays.equals(iArr, b)) {
            z = false;
        } else {
            z = true;
        }
        tjf.f(z);
        if (i != 2 && i != 3) {
            z2 = false;
        }
        tjf.f(z2);
        EGLContext eglCreateContext = EGL14.eglCreateContext(eGLDisplay, q(eGLDisplay, iArr), eGLContext, new int[]{12440, i, 12344}, 0);
        if (eglCreateContext != null && !eglCreateContext.equals(EGL14.EGL_NO_CONTEXT)) {
            c("Error in createEglContext");
            return eglCreateContext;
        }
        EGL14.eglTerminate(eGLDisplay);
        throw new u95(bxb.i(i, "eglCreateContext() failed to create a valid context. The device may not support EGL version "));
    }

    public static EGLSurface i(EGLContext eGLContext, EGLDisplay eGLDisplay) {
        EGLSurface eglCreatePbufferSurface;
        if (t("EGL_KHR_surfaceless_context")) {
            eglCreatePbufferSurface = EGL14.EGL_NO_SURFACE;
        } else {
            eglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, q(eGLDisplay, a), new int[]{12375, 1, 12374, 1, 12344}, 0);
            c("Error creating a new EGL Pbuffer surface");
        }
        m(eGLDisplay, eGLContext, eglCreatePbufferSurface, 1, 1);
        return eglCreatePbufferSurface;
    }

    public static long j() {
        if (o() >= 3) {
            long glFenceSync = GLES30.glFenceSync(37143, 0);
            d();
            GLES20.glFlush();
            d();
            return glFenceSync;
        }
        return 0L;
    }

    public static void k(EGLContext eGLContext, EGLDisplay eGLDisplay) {
        if (eGLDisplay != null && !eGLDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            c("Error releasing context");
            if (eGLContext != null && !eGLContext.equals(EGL14.EGL_NO_CONTEXT)) {
                EGL14.eglDestroyContext(eGLDisplay, eGLContext);
                c("Error destroying context");
            }
        }
    }

    public static void l(EGLDisplay eGLDisplay, EGLSurface eGLSurface) {
        if (eGLDisplay != null && !eGLDisplay.equals(EGL14.EGL_NO_DISPLAY) && eGLSurface != null && !eGLSurface.equals(EGL14.EGL_NO_SURFACE)) {
            EGL14.eglDestroySurface(eGLDisplay, eGLSurface);
            c("Error destroying surface");
        }
    }

    public static void m(EGLDisplay eGLDisplay, EGLContext eGLContext, EGLSurface eGLSurface, int i, int i2) {
        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, eGLContext);
        c("Error making context current");
        n(0, i, i2);
        if (!eGLSurface.equals(EGL14.EGL_NO_SURFACE) && o() >= 3) {
            GLES30.glDrawBuffers(1, new int[]{1029}, 0);
            d();
            GLES30.glReadBuffer(1029);
            d();
        }
    }

    public static void n(int i, int i2, int i3) {
        int[] iArr = new int[1];
        GLES20.glGetIntegerv(36006, iArr, 0);
        if (iArr[0] != i) {
            GLES20.glBindFramebuffer(36160, i);
        }
        d();
        GLES20.glViewport(0, 0, i2, i3);
        d();
    }

    public static long o() {
        int[] iArr = new int[1];
        EGL14.eglQueryContext(EGL14.eglGetDisplay(0), EGL14.eglGetCurrentContext(), 12440, iArr, 0);
        d();
        return iArr[0];
    }

    public static EGLDisplay p() {
        EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
        e("No EGL display.", !eglGetDisplay.equals(EGL14.EGL_NO_DISPLAY));
        e("Error in eglInitialize.", EGL14.eglInitialize(eglGetDisplay, new int[1], 0, new int[1], 0));
        c("Error in getDefaultEglDisplay");
        return eglGetDisplay;
    }

    public static EGLConfig q(EGLDisplay eGLDisplay, int[] iArr) {
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (EGL14.eglChooseConfig(eGLDisplay, iArr, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
            return eGLConfigArr[0];
        }
        throw new u95("eglChooseConfig failed.");
    }

    public static float[] r() {
        return new float[]{-1.0f, -1.0f, 0.0f, 1.0f, 1.0f, -1.0f, 0.0f, 1.0f, -1.0f, 1.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f};
    }

    public static boolean s() {
        if (Build.VERSION.SDK_INT >= 33 && t("EGL_EXT_gl_colorspace_bt2020_pq")) {
            return true;
        }
        return false;
    }

    public static boolean t(String str) {
        String eglQueryString = EGL14.eglQueryString(p(), 12373);
        if (eglQueryString != null && eglQueryString.contains(str)) {
            return true;
        }
        return false;
    }
}

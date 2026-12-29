package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.GLUtils;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL10;
public final class ky4 extends Thread {
    public final SurfaceTexture a;
    public volatile boolean b;
    public boolean c;
    public final ly4 d;

    public ky4(ly4 ly4Var, SurfaceTexture surfaceTexture) {
        this.d = ly4Var;
        this.a = surfaceTexture;
    }

    public final void a() {
        int[] iArr;
        int i;
        boolean z;
        ly4 ly4Var;
        by4 by4Var;
        ly4 ly4Var2 = this.d;
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        ly4Var2.r = egl10;
        EGLDisplay eglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        ly4Var2.f = eglGetDisplay;
        EGLDisplay eGLDisplay = EGL10.EGL_NO_DISPLAY;
        EGL10 egl102 = ly4Var2.r;
        if (eglGetDisplay != eGLDisplay) {
            if (egl102.eglInitialize(eglGetDisplay, new int[2])) {
                int[] iArr2 = new int[1];
                EGLConfig[] eGLConfigArr = new EGLConfig[1];
                if (i64.m(ly4Var2.getContext()).i()) {
                    iArr = new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12344};
                } else {
                    iArr = new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12338, 1, 12337, ly4Var2.getMsaaSamples(), 12344};
                }
                ly4Var2.s = null;
                if (!i64.m(ly4Var2.getContext()).i() && ly4Var2.r.eglChooseConfig(ly4Var2.f, iArr, eGLConfigArr, 1, iArr2) && iArr2[0] != 0) {
                    ly4Var2.s = eGLConfigArr[0];
                } else if (ly4Var2.r.eglChooseConfig(ly4Var2.f, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12344}, eGLConfigArr, 1, iArr2)) {
                    if (iArr2[0] > 0) {
                        ly4Var2.s = eGLConfigArr[0];
                    }
                } else {
                    ay1.b(GLUtils.getEGLErrorString(ly4Var2.r.eglGetError()), "eglChooseConfig failed ");
                    return;
                }
                EGLConfig eGLConfig = ly4Var2.s;
                if (eGLConfig != null) {
                    if (ly4Var2.W == 4) {
                        i = 3;
                    } else {
                        i = 2;
                    }
                    EGL10 egl103 = ly4Var2.r;
                    EGLDisplay eGLDisplay2 = ly4Var2.f;
                    EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
                    EGLContext eglCreateContext = egl103.eglCreateContext(eGLDisplay2, eGLConfig, eGLContext, new int[]{12440, i, 12344});
                    ly4Var2.n = eglCreateContext;
                    if (eglCreateContext != null && eglCreateContext != eGLContext) {
                        ly4Var2.c();
                        ly4Var2.h = ly4Var2.r.eglCreateWindowSurface(ly4Var2.f, ly4Var2.s, ly4Var2.c, null);
                        ly4Var2.c();
                        EGLSurface eGLSurface = ly4Var2.h;
                        if (eGLSurface != null && eGLSurface != EGL10.EGL_NO_SURFACE) {
                            if (ly4Var2.r.eglMakeCurrent(ly4Var2.f, eGLSurface, eGLSurface, ly4Var2.n)) {
                                ly4Var2.c();
                                ly4Var2.w = (GL10) ly4Var2.n.getGL();
                                ly4Var2.c();
                            } else {
                                cze.m(GLUtils.getEGLErrorString(ly4Var2.r.eglGetError()), "eglMakeCurrent failed ");
                                return;
                            }
                        } else {
                            int eglGetError = ly4Var2.r.eglGetError();
                            if (eglGetError == 12299) {
                                ug4.d("eglCreateWindowSurface returned EGL10.EGL_BAD_NATIVE_WINDOW");
                            } else {
                                cze.m(GLUtils.getEGLErrorString(eglGetError), "eglCreateWindowSurface failed ");
                                return;
                            }
                        }
                        this.d.d();
                        long nanoTime = System.nanoTime();
                        while (!this.b) {
                            synchronized (this.d) {
                                if (this.d.L && (by4Var = (ly4Var = this.d).b) != null) {
                                    ly4Var.f(by4Var);
                                    this.d.L = false;
                                }
                            }
                            ly4 ly4Var3 = this.d;
                            if (ly4Var3.b != null && !ly4Var3.K) {
                                long nanoTime2 = System.nanoTime();
                                this.d.e(((float) (nanoTime2 - nanoTime)) / 1.0E9f);
                                if (!this.c) {
                                    this.c = true;
                                    nm.h3(new jy4(this, (byte) 1));
                                }
                                nanoTime = nanoTime2;
                            }
                            try {
                                ly4 ly4Var4 = this.d;
                                if (ly4Var4.b != null && !ly4Var4.K) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                if (z) {
                                    Thread.sleep(100L);
                                } else {
                                    long nanoTime3 = this.d.x - (System.nanoTime() - nanoTime);
                                    if (nanoTime3 > 0) {
                                        Thread.sleep(nanoTime3 / 1000000, (int) (nanoTime3 % 1000000));
                                    }
                                }
                            } catch (InterruptedException unused) {
                            }
                        }
                        return;
                    }
                    i3g.g(ly4Var2.r.eglGetError(), "eglCreateContext failed: ");
                    return;
                }
                gn4.h("eglConfig not initialized");
                return;
            }
            cze.m(GLUtils.getEGLErrorString(ly4Var2.r.eglGetError()), "eglInitialize failed ");
            return;
        }
        cze.m(GLUtils.getEGLErrorString(egl102.eglGetError()), "eglGetDisplay failed ");
    }

    @Override
    public final void run() {
        synchronized (this.d.d) {
            if (this.b) {
                return;
            }
            ly4 ly4Var = this.d;
            ly4Var.c = this.a;
            ly4Var.L = true;
            try {
                a();
            } catch (Exception e) {
                if (!this.b) {
                    ug4.g(e, true);
                    nm.h3(new jy4(this, (byte) 0));
                }
            }
            this.d.i();
        }
    }
}

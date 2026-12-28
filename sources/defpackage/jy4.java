package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.GLUtils;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL10;
public final class jy4 extends Thread {
    public final SurfaceTexture a;
    public volatile boolean b;
    public boolean c;
    public final ky4 d;

    public jy4(ky4 ky4Var, SurfaceTexture surfaceTexture) {
        this.d = ky4Var;
        this.a = surfaceTexture;
    }

    public final void a() {
        int[] iArr;
        int i;
        boolean z;
        ky4 ky4Var;
        ay4 ay4Var;
        ky4 ky4Var2 = this.d;
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        ky4Var2.r = egl10;
        EGLDisplay eglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        ky4Var2.f = eglGetDisplay;
        EGLDisplay eGLDisplay = EGL10.EGL_NO_DISPLAY;
        EGL10 egl102 = ky4Var2.r;
        if (eglGetDisplay != eGLDisplay) {
            if (egl102.eglInitialize(eglGetDisplay, new int[2])) {
                int[] iArr2 = new int[1];
                EGLConfig[] eGLConfigArr = new EGLConfig[1];
                if (h64.m(ky4Var2.getContext()).i()) {
                    iArr = new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12344};
                } else {
                    iArr = new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12338, 1, 12337, ky4Var2.getMsaaSamples(), 12344};
                }
                ky4Var2.s = null;
                if (!h64.m(ky4Var2.getContext()).i() && ky4Var2.r.eglChooseConfig(ky4Var2.f, iArr, eGLConfigArr, 1, iArr2) && iArr2[0] != 0) {
                    ky4Var2.s = eGLConfigArr[0];
                } else if (ky4Var2.r.eglChooseConfig(ky4Var2.f, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12344}, eGLConfigArr, 1, iArr2)) {
                    if (iArr2[0] > 0) {
                        ky4Var2.s = eGLConfigArr[0];
                    }
                } else {
                    zx1.d(GLUtils.getEGLErrorString(ky4Var2.r.eglGetError()), "eglChooseConfig failed ");
                    return;
                }
                EGLConfig eGLConfig = ky4Var2.s;
                if (eGLConfig != null) {
                    if (ky4Var2.W == 4) {
                        i = 3;
                    } else {
                        i = 2;
                    }
                    EGL10 egl103 = ky4Var2.r;
                    EGLDisplay eGLDisplay2 = ky4Var2.f;
                    EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
                    EGLContext eglCreateContext = egl103.eglCreateContext(eGLDisplay2, eGLConfig, eGLContext, new int[]{12440, i, 12344});
                    ky4Var2.n = eglCreateContext;
                    if (eglCreateContext != null && eglCreateContext != eGLContext) {
                        ky4Var2.c();
                        ky4Var2.h = ky4Var2.r.eglCreateWindowSurface(ky4Var2.f, ky4Var2.s, ky4Var2.c, null);
                        ky4Var2.c();
                        EGLSurface eGLSurface = ky4Var2.h;
                        if (eGLSurface != null && eGLSurface != EGL10.EGL_NO_SURFACE) {
                            if (ky4Var2.r.eglMakeCurrent(ky4Var2.f, eGLSurface, eGLSurface, ky4Var2.n)) {
                                ky4Var2.c();
                                ky4Var2.w = (GL10) ky4Var2.n.getGL();
                                ky4Var2.c();
                            } else {
                                wte.n(GLUtils.getEGLErrorString(ky4Var2.r.eglGetError()), "eglMakeCurrent failed ");
                                return;
                            }
                        } else {
                            int eglGetError = ky4Var2.r.eglGetError();
                            if (eglGetError == 12299) {
                                tg4.d("eglCreateWindowSurface returned EGL10.EGL_BAD_NATIVE_WINDOW");
                            } else {
                                wte.n(GLUtils.getEGLErrorString(eglGetError), "eglCreateWindowSurface failed ");
                                return;
                            }
                        }
                        this.d.d();
                        long nanoTime = System.nanoTime();
                        while (!this.b) {
                            synchronized (this.d) {
                                if (this.d.L && (ay4Var = (ky4Var = this.d).b) != null) {
                                    ky4Var.f(ay4Var);
                                    this.d.L = false;
                                }
                            }
                            ky4 ky4Var3 = this.d;
                            if (ky4Var3.b != null && !ky4Var3.K) {
                                long nanoTime2 = System.nanoTime();
                                this.d.e(((float) (nanoTime2 - nanoTime)) / 1.0E9f);
                                if (!this.c) {
                                    this.c = true;
                                    nm.h3(new iy4(this, (byte) 1));
                                }
                                nanoTime = nanoTime2;
                            }
                            try {
                                ky4 ky4Var4 = this.d;
                                if (ky4Var4.b != null && !ky4Var4.K) {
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
                    i1g.f(ky4Var2.r.eglGetError(), "eglCreateContext failed: ");
                    return;
                }
                fn4.g("eglConfig not initialized");
                return;
            }
            wte.n(GLUtils.getEGLErrorString(ky4Var2.r.eglGetError()), "eglInitialize failed ");
            return;
        }
        wte.n(GLUtils.getEGLErrorString(egl102.eglGetError()), "eglGetDisplay failed ");
    }

    @Override
    public final void run() {
        synchronized (this.d.d) {
            if (this.b) {
                return;
            }
            ky4 ky4Var = this.d;
            ky4Var.c = this.a;
            ky4Var.L = true;
            try {
                a();
            } catch (Exception e) {
                if (!this.b) {
                    tg4.g(e, true);
                    nm.h3(new iy4(this, (byte) 0));
                }
            }
            this.d.i();
        }
    }
}

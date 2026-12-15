package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.GLUtils;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL10;
public final class gx4 extends Thread {
    public final SurfaceTexture a;
    public volatile boolean b;
    public boolean c;
    public final hx4 d;

    public gx4(hx4 hx4Var, SurfaceTexture surfaceTexture) {
        this.d = hx4Var;
        this.a = surfaceTexture;
    }

    public final void a() {
        int[] iArr;
        int i;
        boolean z;
        hx4 hx4Var;
        xw4 xw4Var;
        hx4 hx4Var2 = this.d;
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        hx4Var2.r = egl10;
        EGLDisplay eglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        hx4Var2.f = eglGetDisplay;
        EGLDisplay eGLDisplay = EGL10.EGL_NO_DISPLAY;
        EGL10 egl102 = hx4Var2.r;
        if (eglGetDisplay != eGLDisplay) {
            if (egl102.eglInitialize(eglGetDisplay, new int[2])) {
                int[] iArr2 = new int[1];
                EGLConfig[] eGLConfigArr = new EGLConfig[1];
                if (d64.k(hx4Var2.getContext()).h()) {
                    iArr = new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12344};
                } else {
                    iArr = new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12338, 1, 12337, hx4Var2.getMsaaSamples(), 12344};
                }
                hx4Var2.s = null;
                if (!d64.k(hx4Var2.getContext()).h() && hx4Var2.r.eglChooseConfig(hx4Var2.f, iArr, eGLConfigArr, 1, iArr2) && iArr2[0] != 0) {
                    hx4Var2.s = eGLConfigArr[0];
                } else if (hx4Var2.r.eglChooseConfig(hx4Var2.f, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12344}, eGLConfigArr, 1, iArr2)) {
                    if (iArr2[0] > 0) {
                        hx4Var2.s = eGLConfigArr[0];
                    }
                } else {
                    p32.c(GLUtils.getEGLErrorString(hx4Var2.r.eglGetError()), "eglChooseConfig failed ");
                    return;
                }
                EGLConfig eGLConfig = hx4Var2.s;
                if (eGLConfig != null) {
                    if (hx4Var2.T == 4) {
                        i = 3;
                    } else {
                        i = 2;
                    }
                    EGL10 egl103 = hx4Var2.r;
                    EGLDisplay eGLDisplay2 = hx4Var2.f;
                    EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
                    EGLContext eglCreateContext = egl103.eglCreateContext(eGLDisplay2, eGLConfig, eGLContext, new int[]{12440, i, 12344});
                    hx4Var2.n = eglCreateContext;
                    if (eglCreateContext != null && eglCreateContext != eGLContext) {
                        hx4Var2.c();
                        hx4Var2.h = hx4Var2.r.eglCreateWindowSurface(hx4Var2.f, hx4Var2.s, hx4Var2.c, null);
                        hx4Var2.c();
                        EGLSurface eGLSurface = hx4Var2.h;
                        if (eGLSurface != null && eGLSurface != EGL10.EGL_NO_SURFACE) {
                            if (hx4Var2.r.eglMakeCurrent(hx4Var2.f, eGLSurface, eGLSurface, hx4Var2.n)) {
                                hx4Var2.c();
                                hx4Var2.w = (GL10) hx4Var2.n.getGL();
                                hx4Var2.c();
                            } else {
                                pfc.k(GLUtils.getEGLErrorString(hx4Var2.r.eglGetError()), "eglMakeCurrent failed ");
                                return;
                            }
                        } else {
                            int eglGetError = hx4Var2.r.eglGetError();
                            if (eglGetError == 12299) {
                                cg4.d("eglCreateWindowSurface returned EGL10.EGL_BAD_NATIVE_WINDOW");
                            } else {
                                pfc.k(GLUtils.getEGLErrorString(eglGetError), "eglCreateWindowSurface failed ");
                                return;
                            }
                        }
                        this.d.d();
                        long nanoTime = System.nanoTime();
                        while (!this.b) {
                            synchronized (this.d) {
                                if (this.d.I && (xw4Var = (hx4Var = this.d).b) != null) {
                                    hx4Var.f(xw4Var);
                                    this.d.I = false;
                                }
                            }
                            hx4 hx4Var3 = this.d;
                            if (hx4Var3.b != null && !hx4Var3.H) {
                                long nanoTime2 = System.nanoTime();
                                this.d.e(((float) (nanoTime2 - nanoTime)) / 1.0E9f);
                                if (!this.c) {
                                    this.c = true;
                                    bm.f3(new fx4(this, (byte) 1));
                                }
                                nanoTime = nanoTime2;
                            }
                            try {
                                hx4 hx4Var4 = this.d;
                                if (hx4Var4.b != null && !hx4Var4.H) {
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
                    zad.d(hx4Var2.r.eglGetError(), "eglCreateContext failed: ");
                    return;
                }
                lm4.j("eglConfig not initialized");
                return;
            }
            pfc.k(GLUtils.getEGLErrorString(hx4Var2.r.eglGetError()), "eglInitialize failed ");
            return;
        }
        pfc.k(GLUtils.getEGLErrorString(egl102.eglGetError()), "eglGetDisplay failed ");
    }

    @Override
    public final void run() {
        synchronized (this.d.d) {
            if (this.b) {
                return;
            }
            hx4 hx4Var = this.d;
            hx4Var.c = this.a;
            hx4Var.I = true;
            try {
                a();
            } catch (Exception e) {
                if (!this.b) {
                    cg4.g(e, true);
                    bm.f3(new fx4(this, (byte) 0));
                }
            }
            this.d.i();
        }
    }
}

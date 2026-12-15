package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.GLUtils;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL10;
public final class dx4 extends Thread {
    public final SurfaceTexture a;
    public volatile boolean b;
    public boolean c;
    public final ex4 d;

    public dx4(ex4 ex4Var, SurfaceTexture surfaceTexture) {
        this.d = ex4Var;
        this.a = surfaceTexture;
    }

    public final void a() {
        int[] iArr;
        int i;
        boolean z;
        ex4 ex4Var;
        uw4 uw4Var;
        ex4 ex4Var2 = this.d;
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        ex4Var2.r = egl10;
        EGLDisplay eglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        ex4Var2.f = eglGetDisplay;
        EGLDisplay eGLDisplay = EGL10.EGL_NO_DISPLAY;
        EGL10 egl102 = ex4Var2.r;
        if (eglGetDisplay != eGLDisplay) {
            if (egl102.eglInitialize(eglGetDisplay, new int[2])) {
                int[] iArr2 = new int[1];
                EGLConfig[] eGLConfigArr = new EGLConfig[1];
                if (a64.l(ex4Var2.getContext()).h()) {
                    iArr = new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12344};
                } else {
                    iArr = new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12338, 1, 12337, ex4Var2.getMsaaSamples(), 12344};
                }
                ex4Var2.s = null;
                if (!a64.l(ex4Var2.getContext()).h() && ex4Var2.r.eglChooseConfig(ex4Var2.f, iArr, eGLConfigArr, 1, iArr2) && iArr2[0] != 0) {
                    ex4Var2.s = eGLConfigArr[0];
                } else if (ex4Var2.r.eglChooseConfig(ex4Var2.f, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12344}, eGLConfigArr, 1, iArr2)) {
                    if (iArr2[0] > 0) {
                        ex4Var2.s = eGLConfigArr[0];
                    }
                } else {
                    p32.c(GLUtils.getEGLErrorString(ex4Var2.r.eglGetError()), "eglChooseConfig failed ");
                    return;
                }
                EGLConfig eGLConfig = ex4Var2.s;
                if (eGLConfig != null) {
                    if (ex4Var2.T == 4) {
                        i = 3;
                    } else {
                        i = 2;
                    }
                    EGL10 egl103 = ex4Var2.r;
                    EGLDisplay eGLDisplay2 = ex4Var2.f;
                    EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
                    EGLContext eglCreateContext = egl103.eglCreateContext(eGLDisplay2, eGLConfig, eGLContext, new int[]{12440, i, 12344});
                    ex4Var2.n = eglCreateContext;
                    if (eglCreateContext != null && eglCreateContext != eGLContext) {
                        ex4Var2.c();
                        ex4Var2.h = ex4Var2.r.eglCreateWindowSurface(ex4Var2.f, ex4Var2.s, ex4Var2.c, null);
                        ex4Var2.c();
                        EGLSurface eGLSurface = ex4Var2.h;
                        if (eGLSurface != null && eGLSurface != EGL10.EGL_NO_SURFACE) {
                            if (ex4Var2.r.eglMakeCurrent(ex4Var2.f, eGLSurface, eGLSurface, ex4Var2.n)) {
                                ex4Var2.c();
                                ex4Var2.w = (GL10) ex4Var2.n.getGL();
                                ex4Var2.c();
                            } else {
                                gfc.k(GLUtils.getEGLErrorString(ex4Var2.r.eglGetError()), "eglMakeCurrent failed ");
                                return;
                            }
                        } else {
                            int eglGetError = ex4Var2.r.eglGetError();
                            if (eglGetError == 12299) {
                                zf4.d("eglCreateWindowSurface returned EGL10.EGL_BAD_NATIVE_WINDOW");
                            } else {
                                gfc.k(GLUtils.getEGLErrorString(eglGetError), "eglCreateWindowSurface failed ");
                                return;
                            }
                        }
                        this.d.d();
                        long nanoTime = System.nanoTime();
                        while (!this.b) {
                            synchronized (this.d) {
                                if (this.d.I && (uw4Var = (ex4Var = this.d).b) != null) {
                                    ex4Var.f(uw4Var);
                                    this.d.I = false;
                                }
                            }
                            ex4 ex4Var3 = this.d;
                            if (ex4Var3.b != null && !ex4Var3.H) {
                                long nanoTime2 = System.nanoTime();
                                this.d.e(((float) (nanoTime2 - nanoTime)) / 1.0E9f);
                                if (!this.c) {
                                    this.c = true;
                                    bm.f3(new cx4(this, (byte) 1));
                                }
                                nanoTime = nanoTime2;
                            }
                            try {
                                ex4 ex4Var4 = this.d;
                                if (ex4Var4.b != null && !ex4Var4.H) {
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
                    oad.d(ex4Var2.r.eglGetError(), "eglCreateContext failed: ");
                    return;
                }
                im4.j("eglConfig not initialized");
                return;
            }
            gfc.k(GLUtils.getEGLErrorString(ex4Var2.r.eglGetError()), "eglInitialize failed ");
            return;
        }
        gfc.k(GLUtils.getEGLErrorString(egl102.eglGetError()), "eglGetDisplay failed ");
    }

    @Override
    public final void run() {
        synchronized (this.d.d) {
            if (this.b) {
                return;
            }
            ex4 ex4Var = this.d;
            ex4Var.c = this.a;
            ex4Var.I = true;
            try {
                a();
            } catch (Exception e) {
                if (!this.b) {
                    zf4.g(e, true);
                    bm.f3(new cx4(this, (byte) 0));
                }
            }
            this.d.i();
        }
    }
}

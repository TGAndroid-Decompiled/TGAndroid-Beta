package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.GLUtils;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL10;
public final class j25 extends Thread {
    public final SurfaceTexture a;
    public volatile boolean b;
    public boolean c;
    public final k25 d;

    public j25(k25 k25Var, SurfaceTexture surfaceTexture) {
        this.d = k25Var;
        this.a = surfaceTexture;
    }

    public final void a() {
        int[] iArr;
        int i;
        boolean z;
        k25 k25Var;
        a25 a25Var;
        k25 k25Var2 = this.d;
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        k25Var2.r = egl10;
        EGLDisplay eglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        k25Var2.f = eglGetDisplay;
        EGLDisplay eGLDisplay = EGL10.EGL_NO_DISPLAY;
        EGL10 egl102 = k25Var2.r;
        if (eglGetDisplay != eGLDisplay) {
            if (egl102.eglInitialize(eglGetDisplay, new int[2])) {
                int[] iArr2 = new int[1];
                EGLConfig[] eGLConfigArr = new EGLConfig[1];
                if (x94.l(k25Var2.getContext()).i()) {
                    iArr = new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12344};
                } else {
                    iArr = new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12338, 1, 12337, k25Var2.getMsaaSamples(), 12344};
                }
                k25Var2.s = null;
                if (!x94.l(k25Var2.getContext()).i() && k25Var2.r.eglChooseConfig(k25Var2.f, iArr, eGLConfigArr, 1, iArr2) && iArr2[0] != 0) {
                    k25Var2.s = eGLConfigArr[0];
                } else if (k25Var2.r.eglChooseConfig(k25Var2.f, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12344}, eGLConfigArr, 1, iArr2)) {
                    if (iArr2[0] > 0) {
                        k25Var2.s = eGLConfigArr[0];
                    }
                } else {
                    uz1.c(GLUtils.getEGLErrorString(k25Var2.r.eglGetError()), "eglChooseConfig failed ");
                    return;
                }
                EGLConfig eGLConfig = k25Var2.s;
                if (eGLConfig != null) {
                    if (k25Var2.W == 4) {
                        i = 3;
                    } else {
                        i = 2;
                    }
                    EGL10 egl103 = k25Var2.r;
                    EGLDisplay eGLDisplay2 = k25Var2.f;
                    EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
                    EGLContext eglCreateContext = egl103.eglCreateContext(eGLDisplay2, eGLConfig, eGLContext, new int[]{12440, i, 12344});
                    k25Var2.n = eglCreateContext;
                    if (eglCreateContext != null && eglCreateContext != eGLContext) {
                        k25Var2.c();
                        k25Var2.h = k25Var2.r.eglCreateWindowSurface(k25Var2.f, k25Var2.s, k25Var2.c, null);
                        k25Var2.c();
                        EGLSurface eGLSurface = k25Var2.h;
                        if (eGLSurface != null && eGLSurface != EGL10.EGL_NO_SURFACE) {
                            if (k25Var2.r.eglMakeCurrent(k25Var2.f, eGLSurface, eGLSurface, k25Var2.n)) {
                                k25Var2.c();
                                k25Var2.w = (GL10) k25Var2.n.getGL();
                                k25Var2.c();
                            } else {
                                zwd.m(GLUtils.getEGLErrorString(k25Var2.r.eglGetError()), "eglMakeCurrent failed ");
                                return;
                            }
                        } else {
                            int eglGetError = k25Var2.r.eglGetError();
                            if (eglGetError == 12299) {
                                mk4.d("eglCreateWindowSurface returned EGL10.EGL_BAD_NATIVE_WINDOW");
                            } else {
                                zwd.m(GLUtils.getEGLErrorString(eglGetError), "eglCreateWindowSurface failed ");
                                return;
                            }
                        }
                        this.d.d();
                        long nanoTime = System.nanoTime();
                        while (!this.b) {
                            synchronized (this.d) {
                                if (this.d.L && (a25Var = (k25Var = this.d).b) != null) {
                                    k25Var.f(a25Var);
                                    this.d.L = false;
                                }
                            }
                            k25 k25Var3 = this.d;
                            if (k25Var3.b != null && !k25Var3.K) {
                                long nanoTime2 = System.nanoTime();
                                this.d.e(((float) (nanoTime2 - nanoTime)) / 1.0E9f);
                                if (!this.c) {
                                    this.c = true;
                                    an.h3(new i25(this, (byte) 1));
                                }
                                nanoTime = nanoTime2;
                            }
                            try {
                                k25 k25Var4 = this.d;
                                if (k25Var4.b != null && !k25Var4.K) {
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
                    yaf.f(k25Var2.r.eglGetError(), "eglCreateContext failed: ");
                    return;
                }
                ar4.i("eglConfig not initialized");
                return;
            }
            zwd.m(GLUtils.getEGLErrorString(k25Var2.r.eglGetError()), "eglInitialize failed ");
            return;
        }
        zwd.m(GLUtils.getEGLErrorString(egl102.eglGetError()), "eglGetDisplay failed ");
    }

    @Override
    public final void run() {
        synchronized (this.d.d) {
            if (this.b) {
                return;
            }
            k25 k25Var = this.d;
            k25Var.c = this.a;
            k25Var.L = true;
            try {
                a();
            } catch (Exception e) {
                if (!this.b) {
                    mk4.g(e, true);
                    an.h3(new i25(this, (byte) 0));
                }
            }
            this.d.i();
        }
    }
}

package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.GLUtils;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL10;
public final class p25 extends Thread {
    public final SurfaceTexture a;
    public volatile boolean b;
    public boolean c;
    public final q25 d;

    public p25(q25 q25Var, SurfaceTexture surfaceTexture) {
        this.d = q25Var;
        this.a = surfaceTexture;
    }

    public final void a() {
        int[] iArr;
        int i;
        boolean z;
        q25 q25Var;
        g25 g25Var;
        q25 q25Var2 = this.d;
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        q25Var2.r = egl10;
        EGLDisplay eglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        q25Var2.f = eglGetDisplay;
        EGLDisplay eGLDisplay = EGL10.EGL_NO_DISPLAY;
        EGL10 egl102 = q25Var2.r;
        if (eglGetDisplay != eGLDisplay) {
            if (egl102.eglInitialize(eglGetDisplay, new int[2])) {
                int[] iArr2 = new int[1];
                EGLConfig[] eGLConfigArr = new EGLConfig[1];
                if (da4.l(q25Var2.getContext()).i()) {
                    iArr = new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12344};
                } else {
                    iArr = new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12338, 1, 12337, q25Var2.getMsaaSamples(), 12344};
                }
                q25Var2.s = null;
                if (!da4.l(q25Var2.getContext()).i() && q25Var2.r.eglChooseConfig(q25Var2.f, iArr, eGLConfigArr, 1, iArr2) && iArr2[0] != 0) {
                    q25Var2.s = eGLConfigArr[0];
                } else if (q25Var2.r.eglChooseConfig(q25Var2.f, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12344}, eGLConfigArr, 1, iArr2)) {
                    if (iArr2[0] > 0) {
                        q25Var2.s = eGLConfigArr[0];
                    }
                } else {
                    b02.c(GLUtils.getEGLErrorString(q25Var2.r.eglGetError()), "eglChooseConfig failed ");
                    return;
                }
                EGLConfig eGLConfig = q25Var2.s;
                if (eGLConfig != null) {
                    if (q25Var2.W == 4) {
                        i = 3;
                    } else {
                        i = 2;
                    }
                    EGL10 egl103 = q25Var2.r;
                    EGLDisplay eGLDisplay2 = q25Var2.f;
                    EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
                    EGLContext eglCreateContext = egl103.eglCreateContext(eGLDisplay2, eGLConfig, eGLContext, new int[]{12440, i, 12344});
                    q25Var2.n = eglCreateContext;
                    if (eglCreateContext != null && eglCreateContext != eGLContext) {
                        q25Var2.c();
                        q25Var2.h = q25Var2.r.eglCreateWindowSurface(q25Var2.f, q25Var2.s, q25Var2.c, null);
                        q25Var2.c();
                        EGLSurface eGLSurface = q25Var2.h;
                        if (eGLSurface != null && eGLSurface != EGL10.EGL_NO_SURFACE) {
                            if (q25Var2.r.eglMakeCurrent(q25Var2.f, eGLSurface, eGLSurface, q25Var2.n)) {
                                q25Var2.c();
                                q25Var2.w = (GL10) q25Var2.n.getGL();
                                q25Var2.c();
                            } else {
                                w5c.p(GLUtils.getEGLErrorString(q25Var2.r.eglGetError()), "eglMakeCurrent failed ");
                                return;
                            }
                        } else {
                            int eglGetError = q25Var2.r.eglGetError();
                            if (eglGetError == 12299) {
                                tk4.d("eglCreateWindowSurface returned EGL10.EGL_BAD_NATIVE_WINDOW");
                            } else {
                                w5c.p(GLUtils.getEGLErrorString(eglGetError), "eglCreateWindowSurface failed ");
                                return;
                            }
                        }
                        this.d.d();
                        long nanoTime = System.nanoTime();
                        while (!this.b) {
                            synchronized (this.d) {
                                if (this.d.L && (g25Var = (q25Var = this.d).b) != null) {
                                    q25Var.f(g25Var);
                                    this.d.L = false;
                                }
                            }
                            q25 q25Var3 = this.d;
                            if (q25Var3.b != null && !q25Var3.K) {
                                long nanoTime2 = System.nanoTime();
                                this.d.e(((float) (nanoTime2 - nanoTime)) / 1.0E9f);
                                if (!this.c) {
                                    this.c = true;
                                    cn.g3(new o25(this, (byte) 1));
                                }
                                nanoTime = nanoTime2;
                            }
                            try {
                                q25 q25Var4 = this.d;
                                if (q25Var4.b != null && !q25Var4.K) {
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
                    uod.g(q25Var2.r.eglGetError(), "eglCreateContext failed: ");
                    return;
                }
                jr4.h("eglConfig not initialized");
                return;
            }
            w5c.p(GLUtils.getEGLErrorString(q25Var2.r.eglGetError()), "eglInitialize failed ");
            return;
        }
        w5c.p(GLUtils.getEGLErrorString(egl102.eglGetError()), "eglGetDisplay failed ");
    }

    @Override
    public final void run() {
        synchronized (this.d.d) {
            if (this.b) {
                return;
            }
            q25 q25Var = this.d;
            q25Var.c = this.a;
            q25Var.L = true;
            try {
                a();
            } catch (Exception e) {
                if (!this.b) {
                    tk4.g(e, true);
                    cn.g3(new o25(this, (byte) 0));
                }
            }
            this.d.i();
        }
    }
}

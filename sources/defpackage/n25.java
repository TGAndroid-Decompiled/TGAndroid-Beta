package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.GLUtils;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL10;
public final class n25 extends Thread {
    public final SurfaceTexture a;
    public volatile boolean b;
    public boolean c;
    public final o25 d;

    public n25(o25 o25Var, SurfaceTexture surfaceTexture) {
        this.d = o25Var;
        this.a = surfaceTexture;
    }

    public final void a() {
        int[] iArr;
        int i;
        boolean z;
        o25 o25Var;
        e25 e25Var;
        o25 o25Var2 = this.d;
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        o25Var2.r = egl10;
        EGLDisplay eglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        o25Var2.f = eglGetDisplay;
        EGLDisplay eGLDisplay = EGL10.EGL_NO_DISPLAY;
        EGL10 egl102 = o25Var2.r;
        if (eglGetDisplay != eGLDisplay) {
            if (egl102.eglInitialize(eglGetDisplay, new int[2])) {
                int[] iArr2 = new int[1];
                EGLConfig[] eGLConfigArr = new EGLConfig[1];
                if (ba4.l(o25Var2.getContext()).i()) {
                    iArr = new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12344};
                } else {
                    iArr = new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12338, 1, 12337, o25Var2.getMsaaSamples(), 12344};
                }
                o25Var2.s = null;
                if (!ba4.l(o25Var2.getContext()).i() && o25Var2.r.eglChooseConfig(o25Var2.f, iArr, eGLConfigArr, 1, iArr2) && iArr2[0] != 0) {
                    o25Var2.s = eGLConfigArr[0];
                } else if (o25Var2.r.eglChooseConfig(o25Var2.f, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12344}, eGLConfigArr, 1, iArr2)) {
                    if (iArr2[0] > 0) {
                        o25Var2.s = eGLConfigArr[0];
                    }
                } else {
                    zz1.d(GLUtils.getEGLErrorString(o25Var2.r.eglGetError()), "eglChooseConfig failed ");
                    return;
                }
                EGLConfig eGLConfig = o25Var2.s;
                if (eGLConfig != null) {
                    if (o25Var2.W == 4) {
                        i = 3;
                    } else {
                        i = 2;
                    }
                    EGL10 egl103 = o25Var2.r;
                    EGLDisplay eGLDisplay2 = o25Var2.f;
                    EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
                    EGLContext eglCreateContext = egl103.eglCreateContext(eGLDisplay2, eGLConfig, eGLContext, new int[]{12440, i, 12344});
                    o25Var2.n = eglCreateContext;
                    if (eglCreateContext != null && eglCreateContext != eGLContext) {
                        o25Var2.c();
                        o25Var2.h = o25Var2.r.eglCreateWindowSurface(o25Var2.f, o25Var2.s, o25Var2.c, null);
                        o25Var2.c();
                        EGLSurface eGLSurface = o25Var2.h;
                        if (eGLSurface != null && eGLSurface != EGL10.EGL_NO_SURFACE) {
                            if (o25Var2.r.eglMakeCurrent(o25Var2.f, eGLSurface, eGLSurface, o25Var2.n)) {
                                o25Var2.c();
                                o25Var2.w = (GL10) o25Var2.n.getGL();
                                o25Var2.c();
                            } else {
                                qac.o(GLUtils.getEGLErrorString(o25Var2.r.eglGetError()), "eglMakeCurrent failed ");
                                return;
                            }
                        } else {
                            int eglGetError = o25Var2.r.eglGetError();
                            if (eglGetError == 12299) {
                                rk4.d("eglCreateWindowSurface returned EGL10.EGL_BAD_NATIVE_WINDOW");
                            } else {
                                qac.o(GLUtils.getEGLErrorString(eglGetError), "eglCreateWindowSurface failed ");
                                return;
                            }
                        }
                        this.d.d();
                        long nanoTime = System.nanoTime();
                        while (!this.b) {
                            synchronized (this.d) {
                                if (this.d.L && (e25Var = (o25Var = this.d).b) != null) {
                                    o25Var.f(e25Var);
                                    this.d.L = false;
                                }
                            }
                            o25 o25Var3 = this.d;
                            if (o25Var3.b != null && !o25Var3.K) {
                                long nanoTime2 = System.nanoTime();
                                this.d.e(((float) (nanoTime2 - nanoTime)) / 1.0E9f);
                                if (!this.c) {
                                    this.c = true;
                                    cn.g3(new m25(this, (byte) 1));
                                }
                                nanoTime = nanoTime2;
                            }
                            try {
                                o25 o25Var4 = this.d;
                                if (o25Var4.b != null && !o25Var4.K) {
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
                    pod.g(o25Var2.r.eglGetError(), "eglCreateContext failed: ");
                    return;
                }
                hr4.g("eglConfig not initialized");
                return;
            }
            qac.o(GLUtils.getEGLErrorString(o25Var2.r.eglGetError()), "eglInitialize failed ");
            return;
        }
        qac.o(GLUtils.getEGLErrorString(egl102.eglGetError()), "eglGetDisplay failed ");
    }

    @Override
    public final void run() {
        synchronized (this.d.d) {
            if (this.b) {
                return;
            }
            o25 o25Var = this.d;
            o25Var.c = this.a;
            o25Var.L = true;
            try {
                a();
            } catch (Exception e) {
                if (!this.b) {
                    rk4.g(e, true);
                    cn.g3(new m25(this, (byte) 0));
                }
            }
            this.d.i();
        }
    }
}

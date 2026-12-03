package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.GLUtils;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL10;
public final class aw4 extends Thread {
    public final SurfaceTexture a;
    public volatile boolean b;
    public boolean c;
    public final bw4 d;

    public aw4(bw4 bw4Var, SurfaceTexture surfaceTexture) {
        this.d = bw4Var;
        this.a = surfaceTexture;
    }

    public final void a() {
        int[] iArr;
        int i;
        boolean z;
        bw4 bw4Var;
        rv4 rv4Var;
        bw4 bw4Var2 = this.d;
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        bw4Var2.r = egl10;
        EGLDisplay eglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        bw4Var2.f = eglGetDisplay;
        EGLDisplay eGLDisplay = EGL10.EGL_NO_DISPLAY;
        EGL10 egl102 = bw4Var2.r;
        if (eglGetDisplay != eGLDisplay) {
            if (egl102.eglInitialize(eglGetDisplay, new int[2])) {
                int[] iArr2 = new int[1];
                EGLConfig[] eGLConfigArr = new EGLConfig[1];
                if (g54.l(bw4Var2.getContext()).h()) {
                    iArr = new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12344};
                } else {
                    iArr = new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12338, 1, 12337, bw4Var2.getMsaaSamples(), 12344};
                }
                bw4Var2.s = null;
                if (!g54.l(bw4Var2.getContext()).h() && bw4Var2.r.eglChooseConfig(bw4Var2.f, iArr, eGLConfigArr, 1, iArr2) && iArr2[0] != 0) {
                    bw4Var2.s = eGLConfigArr[0];
                } else if (bw4Var2.r.eglChooseConfig(bw4Var2.f, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12344}, eGLConfigArr, 1, iArr2)) {
                    if (iArr2[0] > 0) {
                        bw4Var2.s = eGLConfigArr[0];
                    }
                } else {
                    l32.b(GLUtils.getEGLErrorString(bw4Var2.r.eglGetError()), "eglChooseConfig failed ");
                    return;
                }
                EGLConfig eGLConfig = bw4Var2.s;
                if (eGLConfig != null) {
                    if (bw4Var2.T == 4) {
                        i = 3;
                    } else {
                        i = 2;
                    }
                    EGL10 egl103 = bw4Var2.r;
                    EGLDisplay eGLDisplay2 = bw4Var2.f;
                    EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
                    EGLContext eglCreateContext = egl103.eglCreateContext(eGLDisplay2, eGLConfig, eGLContext, new int[]{12440, i, 12344});
                    bw4Var2.n = eglCreateContext;
                    if (eglCreateContext != null && eglCreateContext != eGLContext) {
                        bw4Var2.c();
                        bw4Var2.h = bw4Var2.r.eglCreateWindowSurface(bw4Var2.f, bw4Var2.s, bw4Var2.c, null);
                        bw4Var2.c();
                        EGLSurface eGLSurface = bw4Var2.h;
                        if (eGLSurface != null && eGLSurface != EGL10.EGL_NO_SURFACE) {
                            if (bw4Var2.r.eglMakeCurrent(bw4Var2.f, eGLSurface, eGLSurface, bw4Var2.n)) {
                                bw4Var2.c();
                                bw4Var2.w = (GL10) bw4Var2.n.getGL();
                                bw4Var2.c();
                            } else {
                                rkc.d(GLUtils.getEGLErrorString(bw4Var2.r.eglGetError()), "eglMakeCurrent failed ");
                                return;
                            }
                        } else {
                            int eglGetError = bw4Var2.r.eglGetError();
                            if (eglGetError == 12299) {
                                ve4.d("eglCreateWindowSurface returned EGL10.EGL_BAD_NATIVE_WINDOW");
                            } else {
                                rkc.d(GLUtils.getEGLErrorString(eglGetError), "eglCreateWindowSurface failed ");
                                return;
                            }
                        }
                        this.d.d();
                        long nanoTime = System.nanoTime();
                        while (!this.b) {
                            synchronized (this.d) {
                                if (this.d.I && (rv4Var = (bw4Var = this.d).b) != null) {
                                    bw4Var.f(rv4Var);
                                    this.d.I = false;
                                }
                            }
                            bw4 bw4Var3 = this.d;
                            if (bw4Var3.b != null && !bw4Var3.H) {
                                long nanoTime2 = System.nanoTime();
                                this.d.e(((float) (nanoTime2 - nanoTime)) / 1.0E9f);
                                if (!this.c) {
                                    this.c = true;
                                    pl.e3(new zv4(this, (byte) 1));
                                }
                                nanoTime = nanoTime2;
                            }
                            try {
                                bw4 bw4Var4 = this.d;
                                if (bw4Var4.b != null && !bw4Var4.H) {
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
                    h7d.g(bw4Var2.r.eglGetError(), "eglCreateContext failed: ");
                    return;
                }
                el4.i("eglConfig not initialized");
                return;
            }
            rkc.d(GLUtils.getEGLErrorString(bw4Var2.r.eglGetError()), "eglInitialize failed ");
            return;
        }
        rkc.d(GLUtils.getEGLErrorString(egl102.eglGetError()), "eglGetDisplay failed ");
    }

    @Override
    public final void run() {
        synchronized (this.d.d) {
            if (this.b) {
                return;
            }
            bw4 bw4Var = this.d;
            bw4Var.c = this.a;
            bw4Var.I = true;
            try {
                a();
            } catch (Exception e) {
                if (!this.b) {
                    ve4.g(e, true);
                    pl.e3(new zv4(this, (byte) 0));
                }
            }
            this.d.i();
        }
    }
}

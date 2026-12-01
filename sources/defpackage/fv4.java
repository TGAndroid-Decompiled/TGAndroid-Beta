package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.GLUtils;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL10;
public final class fv4 extends Thread {
    public final SurfaceTexture a;
    public volatile boolean b;
    public boolean c;
    public final gv4 d;

    public fv4(gv4 gv4Var, SurfaceTexture surfaceTexture) {
        this.d = gv4Var;
        this.a = surfaceTexture;
    }

    public final void a() {
        int[] iArr;
        int i;
        boolean z;
        gv4 gv4Var;
        wu4 wu4Var;
        gv4 gv4Var2 = this.d;
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        gv4Var2.r = egl10;
        EGLDisplay eglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        gv4Var2.f = eglGetDisplay;
        EGLDisplay eGLDisplay = EGL10.EGL_NO_DISPLAY;
        EGL10 egl102 = gv4Var2.r;
        if (eglGetDisplay != eGLDisplay) {
            if (egl102.eglInitialize(eglGetDisplay, new int[2])) {
                int[] iArr2 = new int[1];
                EGLConfig[] eGLConfigArr = new EGLConfig[1];
                if (k44.l(gv4Var2.getContext()).h()) {
                    iArr = new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12344};
                } else {
                    iArr = new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12338, 1, 12337, gv4Var2.getMsaaSamples(), 12344};
                }
                gv4Var2.s = null;
                if (!k44.l(gv4Var2.getContext()).h() && gv4Var2.r.eglChooseConfig(gv4Var2.f, iArr, eGLConfigArr, 1, iArr2) && iArr2[0] != 0) {
                    gv4Var2.s = eGLConfigArr[0];
                } else if (gv4Var2.r.eglChooseConfig(gv4Var2.f, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12344}, eGLConfigArr, 1, iArr2)) {
                    if (iArr2[0] > 0) {
                        gv4Var2.s = eGLConfigArr[0];
                    }
                } else {
                    x22.b(GLUtils.getEGLErrorString(gv4Var2.r.eglGetError()), "eglChooseConfig failed ");
                    return;
                }
                EGLConfig eGLConfig = gv4Var2.s;
                if (eGLConfig != null) {
                    if (gv4Var2.T == 4) {
                        i = 3;
                    } else {
                        i = 2;
                    }
                    EGL10 egl103 = gv4Var2.r;
                    EGLDisplay eGLDisplay2 = gv4Var2.f;
                    EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
                    EGLContext eglCreateContext = egl103.eglCreateContext(eGLDisplay2, eGLConfig, eGLContext, new int[]{12440, i, 12344});
                    gv4Var2.n = eglCreateContext;
                    if (eglCreateContext != null && eglCreateContext != eGLContext) {
                        gv4Var2.c();
                        gv4Var2.h = gv4Var2.r.eglCreateWindowSurface(gv4Var2.f, gv4Var2.s, gv4Var2.c, null);
                        gv4Var2.c();
                        EGLSurface eGLSurface = gv4Var2.h;
                        if (eGLSurface != null && eGLSurface != EGL10.EGL_NO_SURFACE) {
                            if (gv4Var2.r.eglMakeCurrent(gv4Var2.f, eGLSurface, eGLSurface, gv4Var2.n)) {
                                gv4Var2.c();
                                gv4Var2.w = (GL10) gv4Var2.n.getGL();
                                gv4Var2.c();
                            } else {
                                nic.e(GLUtils.getEGLErrorString(gv4Var2.r.eglGetError()), "eglMakeCurrent failed ");
                                return;
                            }
                        } else {
                            int eglGetError = gv4Var2.r.eglGetError();
                            if (eglGetError == 12299) {
                                zd4.d("eglCreateWindowSurface returned EGL10.EGL_BAD_NATIVE_WINDOW");
                            } else {
                                nic.e(GLUtils.getEGLErrorString(eglGetError), "eglCreateWindowSurface failed ");
                                return;
                            }
                        }
                        this.d.d();
                        long nanoTime = System.nanoTime();
                        while (!this.b) {
                            synchronized (this.d) {
                                if (this.d.I && (wu4Var = (gv4Var = this.d).b) != null) {
                                    gv4Var.f(wu4Var);
                                    this.d.I = false;
                                }
                            }
                            gv4 gv4Var3 = this.d;
                            if (gv4Var3.b != null && !gv4Var3.H) {
                                long nanoTime2 = System.nanoTime();
                                this.d.e(((float) (nanoTime2 - nanoTime)) / 1.0E9f);
                                if (!this.c) {
                                    this.c = true;
                                    gl.d3(new ev4(this, (byte) 1));
                                }
                                nanoTime = nanoTime2;
                            }
                            try {
                                gv4 gv4Var4 = this.d;
                                if (gv4Var4.b != null && !gv4Var4.H) {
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
                    u5d.g(gv4Var2.r.eglGetError(), "eglCreateContext failed: ");
                    return;
                }
                kk4.i("eglConfig not initialized");
                return;
            }
            nic.e(GLUtils.getEGLErrorString(gv4Var2.r.eglGetError()), "eglInitialize failed ");
            return;
        }
        nic.e(GLUtils.getEGLErrorString(egl102.eglGetError()), "eglGetDisplay failed ");
    }

    @Override
    public final void run() {
        synchronized (this.d.d) {
            if (this.b) {
                return;
            }
            gv4 gv4Var = this.d;
            gv4Var.c = this.a;
            gv4Var.I = true;
            try {
                a();
            } catch (Exception e) {
                if (!this.b) {
                    zd4.g(e, true);
                    gl.d3(new ev4(this, (byte) 0));
                }
            }
            this.d.i();
        }
    }
}

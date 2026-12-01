package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.GLUtils;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL10;
public final class gv4 extends Thread {
    public final SurfaceTexture a;
    public volatile boolean b;
    public boolean c;
    public final hv4 d;

    public gv4(hv4 hv4Var, SurfaceTexture surfaceTexture) {
        this.d = hv4Var;
        this.a = surfaceTexture;
    }

    public final void a() {
        int[] iArr;
        int i;
        boolean z;
        hv4 hv4Var;
        xu4 xu4Var;
        hv4 hv4Var2 = this.d;
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        hv4Var2.r = egl10;
        EGLDisplay eglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        hv4Var2.f = eglGetDisplay;
        EGLDisplay eGLDisplay = EGL10.EGL_NO_DISPLAY;
        EGL10 egl102 = hv4Var2.r;
        if (eglGetDisplay != eGLDisplay) {
            if (egl102.eglInitialize(eglGetDisplay, new int[2])) {
                int[] iArr2 = new int[1];
                EGLConfig[] eGLConfigArr = new EGLConfig[1];
                if (l44.l(hv4Var2.getContext()).h()) {
                    iArr = new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12344};
                } else {
                    iArr = new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12338, 1, 12337, hv4Var2.getMsaaSamples(), 12344};
                }
                hv4Var2.s = null;
                if (!l44.l(hv4Var2.getContext()).h() && hv4Var2.r.eglChooseConfig(hv4Var2.f, iArr, eGLConfigArr, 1, iArr2) && iArr2[0] != 0) {
                    hv4Var2.s = eGLConfigArr[0];
                } else if (hv4Var2.r.eglChooseConfig(hv4Var2.f, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12344}, eGLConfigArr, 1, iArr2)) {
                    if (iArr2[0] > 0) {
                        hv4Var2.s = eGLConfigArr[0];
                    }
                } else {
                    x22.d(GLUtils.getEGLErrorString(hv4Var2.r.eglGetError()), "eglChooseConfig failed ");
                    return;
                }
                EGLConfig eGLConfig = hv4Var2.s;
                if (eGLConfig != null) {
                    if (hv4Var2.T == 4) {
                        i = 3;
                    } else {
                        i = 2;
                    }
                    EGL10 egl103 = hv4Var2.r;
                    EGLDisplay eGLDisplay2 = hv4Var2.f;
                    EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
                    EGLContext eglCreateContext = egl103.eglCreateContext(eGLDisplay2, eGLConfig, eGLContext, new int[]{12440, i, 12344});
                    hv4Var2.n = eglCreateContext;
                    if (eglCreateContext != null && eglCreateContext != eGLContext) {
                        hv4Var2.c();
                        hv4Var2.h = hv4Var2.r.eglCreateWindowSurface(hv4Var2.f, hv4Var2.s, hv4Var2.c, null);
                        hv4Var2.c();
                        EGLSurface eGLSurface = hv4Var2.h;
                        if (eGLSurface != null && eGLSurface != EGL10.EGL_NO_SURFACE) {
                            if (hv4Var2.r.eglMakeCurrent(hv4Var2.f, eGLSurface, eGLSurface, hv4Var2.n)) {
                                hv4Var2.c();
                                hv4Var2.w = (GL10) hv4Var2.n.getGL();
                                hv4Var2.c();
                            } else {
                                kic.e(GLUtils.getEGLErrorString(hv4Var2.r.eglGetError()), "eglMakeCurrent failed ");
                                return;
                            }
                        } else {
                            int eglGetError = hv4Var2.r.eglGetError();
                            if (eglGetError == 12299) {
                                ae4.d("eglCreateWindowSurface returned EGL10.EGL_BAD_NATIVE_WINDOW");
                            } else {
                                kic.e(GLUtils.getEGLErrorString(eglGetError), "eglCreateWindowSurface failed ");
                                return;
                            }
                        }
                        this.d.d();
                        long nanoTime = System.nanoTime();
                        while (!this.b) {
                            synchronized (this.d) {
                                if (this.d.I && (xu4Var = (hv4Var = this.d).b) != null) {
                                    hv4Var.f(xu4Var);
                                    this.d.I = false;
                                }
                            }
                            hv4 hv4Var3 = this.d;
                            if (hv4Var3.b != null && !hv4Var3.H) {
                                long nanoTime2 = System.nanoTime();
                                this.d.e(((float) (nanoTime2 - nanoTime)) / 1.0E9f);
                                if (!this.c) {
                                    this.c = true;
                                    gl.d3(new fv4(this, (byte) 1));
                                }
                                nanoTime = nanoTime2;
                            }
                            try {
                                hv4 hv4Var4 = this.d;
                                if (hv4Var4.b != null && !hv4Var4.H) {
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
                    s5d.g(hv4Var2.r.eglGetError(), "eglCreateContext failed: ");
                    return;
                }
                kk4.j("eglConfig not initialized");
                return;
            }
            kic.e(GLUtils.getEGLErrorString(hv4Var2.r.eglGetError()), "eglInitialize failed ");
            return;
        }
        kic.e(GLUtils.getEGLErrorString(egl102.eglGetError()), "eglGetDisplay failed ");
    }

    @Override
    public final void run() {
        synchronized (this.d.d) {
            if (this.b) {
                return;
            }
            hv4 hv4Var = this.d;
            hv4Var.c = this.a;
            hv4Var.I = true;
            try {
                a();
            } catch (Exception e) {
                if (!this.b) {
                    ae4.g(e, true);
                    gl.d3(new fv4(this, (byte) 0));
                }
            }
            this.d.i();
        }
    }
}

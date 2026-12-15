package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.GLUtils;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL10;
public final class fx4 extends Thread {
    public final SurfaceTexture a;
    public volatile boolean b;
    public boolean c;
    public final gx4 d;

    public fx4(gx4 gx4Var, SurfaceTexture surfaceTexture) {
        this.d = gx4Var;
        this.a = surfaceTexture;
    }

    public final void a() {
        int[] iArr;
        int i;
        boolean z;
        gx4 gx4Var;
        ww4 ww4Var;
        gx4 gx4Var2 = this.d;
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        gx4Var2.r = egl10;
        EGLDisplay eglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        gx4Var2.f = eglGetDisplay;
        EGLDisplay eGLDisplay = EGL10.EGL_NO_DISPLAY;
        EGL10 egl102 = gx4Var2.r;
        if (eglGetDisplay != eGLDisplay) {
            if (egl102.eglInitialize(eglGetDisplay, new int[2])) {
                int[] iArr2 = new int[1];
                EGLConfig[] eGLConfigArr = new EGLConfig[1];
                if (c64.k(gx4Var2.getContext()).h()) {
                    iArr = new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12344};
                } else {
                    iArr = new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12338, 1, 12337, gx4Var2.getMsaaSamples(), 12344};
                }
                gx4Var2.s = null;
                if (!c64.k(gx4Var2.getContext()).h() && gx4Var2.r.eglChooseConfig(gx4Var2.f, iArr, eGLConfigArr, 1, iArr2) && iArr2[0] != 0) {
                    gx4Var2.s = eGLConfigArr[0];
                } else if (gx4Var2.r.eglChooseConfig(gx4Var2.f, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12344}, eGLConfigArr, 1, iArr2)) {
                    if (iArr2[0] > 0) {
                        gx4Var2.s = eGLConfigArr[0];
                    }
                } else {
                    p32.c(GLUtils.getEGLErrorString(gx4Var2.r.eglGetError()), "eglChooseConfig failed ");
                    return;
                }
                EGLConfig eGLConfig = gx4Var2.s;
                if (eGLConfig != null) {
                    if (gx4Var2.T == 4) {
                        i = 3;
                    } else {
                        i = 2;
                    }
                    EGL10 egl103 = gx4Var2.r;
                    EGLDisplay eGLDisplay2 = gx4Var2.f;
                    EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
                    EGLContext eglCreateContext = egl103.eglCreateContext(eGLDisplay2, eGLConfig, eGLContext, new int[]{12440, i, 12344});
                    gx4Var2.n = eglCreateContext;
                    if (eglCreateContext != null && eglCreateContext != eGLContext) {
                        gx4Var2.c();
                        gx4Var2.h = gx4Var2.r.eglCreateWindowSurface(gx4Var2.f, gx4Var2.s, gx4Var2.c, null);
                        gx4Var2.c();
                        EGLSurface eGLSurface = gx4Var2.h;
                        if (eGLSurface != null && eGLSurface != EGL10.EGL_NO_SURFACE) {
                            if (gx4Var2.r.eglMakeCurrent(gx4Var2.f, eGLSurface, eGLSurface, gx4Var2.n)) {
                                gx4Var2.c();
                                gx4Var2.w = (GL10) gx4Var2.n.getGL();
                                gx4Var2.c();
                            } else {
                                nfc.k(GLUtils.getEGLErrorString(gx4Var2.r.eglGetError()), "eglMakeCurrent failed ");
                                return;
                            }
                        } else {
                            int eglGetError = gx4Var2.r.eglGetError();
                            if (eglGetError == 12299) {
                                bg4.d("eglCreateWindowSurface returned EGL10.EGL_BAD_NATIVE_WINDOW");
                            } else {
                                nfc.k(GLUtils.getEGLErrorString(eglGetError), "eglCreateWindowSurface failed ");
                                return;
                            }
                        }
                        this.d.d();
                        long nanoTime = System.nanoTime();
                        while (!this.b) {
                            synchronized (this.d) {
                                if (this.d.I && (ww4Var = (gx4Var = this.d).b) != null) {
                                    gx4Var.f(ww4Var);
                                    this.d.I = false;
                                }
                            }
                            gx4 gx4Var3 = this.d;
                            if (gx4Var3.b != null && !gx4Var3.H) {
                                long nanoTime2 = System.nanoTime();
                                this.d.e(((float) (nanoTime2 - nanoTime)) / 1.0E9f);
                                if (!this.c) {
                                    this.c = true;
                                    bm.f3(new ex4(this, (byte) 1));
                                }
                                nanoTime = nanoTime2;
                            }
                            try {
                                gx4 gx4Var4 = this.d;
                                if (gx4Var4.b != null && !gx4Var4.H) {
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
                    xad.d(gx4Var2.r.eglGetError(), "eglCreateContext failed: ");
                    return;
                }
                km4.j("eglConfig not initialized");
                return;
            }
            nfc.k(GLUtils.getEGLErrorString(gx4Var2.r.eglGetError()), "eglInitialize failed ");
            return;
        }
        nfc.k(GLUtils.getEGLErrorString(egl102.eglGetError()), "eglGetDisplay failed ");
    }

    @Override
    public final void run() {
        synchronized (this.d.d) {
            if (this.b) {
                return;
            }
            gx4 gx4Var = this.d;
            gx4Var.c = this.a;
            gx4Var.I = true;
            try {
                a();
            } catch (Exception e) {
                if (!this.b) {
                    bg4.g(e, true);
                    bm.f3(new ex4(this, (byte) 0));
                }
            }
            this.d.i();
        }
    }
}

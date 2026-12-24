package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.GLUtils;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL10;
public final class nx4 extends Thread {
    public final SurfaceTexture a;
    public volatile boolean b;
    public boolean c;
    public final ox4 d;

    public nx4(ox4 ox4Var, SurfaceTexture surfaceTexture) {
        this.d = ox4Var;
        this.a = surfaceTexture;
    }

    public final void a() {
        int[] iArr;
        int i;
        boolean z;
        ox4 ox4Var;
        ex4 ex4Var;
        ox4 ox4Var2 = this.d;
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        ox4Var2.r = egl10;
        EGLDisplay eglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        ox4Var2.f = eglGetDisplay;
        EGLDisplay eGLDisplay = EGL10.EGL_NO_DISPLAY;
        EGL10 egl102 = ox4Var2.r;
        if (eglGetDisplay != eGLDisplay) {
            if (egl102.eglInitialize(eglGetDisplay, new int[2])) {
                int[] iArr2 = new int[1];
                EGLConfig[] eGLConfigArr = new EGLConfig[1];
                if (b64.k(ox4Var2.getContext()).h()) {
                    iArr = new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12344};
                } else {
                    iArr = new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12338, 1, 12337, ox4Var2.getMsaaSamples(), 12344};
                }
                ox4Var2.s = null;
                if (!b64.k(ox4Var2.getContext()).h() && ox4Var2.r.eglChooseConfig(ox4Var2.f, iArr, eGLConfigArr, 1, iArr2) && iArr2[0] != 0) {
                    ox4Var2.s = eGLConfigArr[0];
                } else if (ox4Var2.r.eglChooseConfig(ox4Var2.f, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12344}, eGLConfigArr, 1, iArr2)) {
                    if (iArr2[0] > 0) {
                        ox4Var2.s = eGLConfigArr[0];
                    }
                } else {
                    i32.c(GLUtils.getEGLErrorString(ox4Var2.r.eglGetError()), "eglChooseConfig failed ");
                    return;
                }
                EGLConfig eGLConfig = ox4Var2.s;
                if (eGLConfig != null) {
                    if (ox4Var2.T == 4) {
                        i = 3;
                    } else {
                        i = 2;
                    }
                    EGL10 egl103 = ox4Var2.r;
                    EGLDisplay eGLDisplay2 = ox4Var2.f;
                    EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
                    EGLContext eglCreateContext = egl103.eglCreateContext(eGLDisplay2, eGLConfig, eGLContext, new int[]{12440, i, 12344});
                    ox4Var2.n = eglCreateContext;
                    if (eglCreateContext != null && eglCreateContext != eGLContext) {
                        ox4Var2.c();
                        ox4Var2.h = ox4Var2.r.eglCreateWindowSurface(ox4Var2.f, ox4Var2.s, ox4Var2.c, null);
                        ox4Var2.c();
                        EGLSurface eGLSurface = ox4Var2.h;
                        if (eGLSurface != null && eGLSurface != EGL10.EGL_NO_SURFACE) {
                            if (ox4Var2.r.eglMakeCurrent(ox4Var2.f, eGLSurface, eGLSurface, ox4Var2.n)) {
                                ox4Var2.c();
                                ox4Var2.w = (GL10) ox4Var2.n.getGL();
                                ox4Var2.c();
                            } else {
                                xhc.l(GLUtils.getEGLErrorString(ox4Var2.r.eglGetError()), "eglMakeCurrent failed ");
                                return;
                            }
                        } else {
                            int eglGetError = ox4Var2.r.eglGetError();
                            if (eglGetError == 12299) {
                                zf4.d("eglCreateWindowSurface returned EGL10.EGL_BAD_NATIVE_WINDOW");
                            } else {
                                xhc.l(GLUtils.getEGLErrorString(eglGetError), "eglCreateWindowSurface failed ");
                                return;
                            }
                        }
                        this.d.d();
                        long nanoTime = System.nanoTime();
                        while (!this.b) {
                            synchronized (this.d) {
                                if (this.d.I && (ex4Var = (ox4Var = this.d).b) != null) {
                                    ox4Var.f(ex4Var);
                                    this.d.I = false;
                                }
                            }
                            ox4 ox4Var3 = this.d;
                            if (ox4Var3.b != null && !ox4Var3.H) {
                                long nanoTime2 = System.nanoTime();
                                this.d.e(((float) (nanoTime2 - nanoTime)) / 1.0E9f);
                                if (!this.c) {
                                    this.c = true;
                                    bm.g3(new mx4(this, (byte) 1));
                                }
                                nanoTime = nanoTime2;
                            }
                            try {
                                ox4 ox4Var4 = this.d;
                                if (ox4Var4.b != null && !ox4Var4.H) {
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
                    hed.c(ox4Var2.r.eglGetError(), "eglCreateContext failed: ");
                    return;
                }
                nm4.j("eglConfig not initialized");
                return;
            }
            xhc.l(GLUtils.getEGLErrorString(ox4Var2.r.eglGetError()), "eglInitialize failed ");
            return;
        }
        xhc.l(GLUtils.getEGLErrorString(egl102.eglGetError()), "eglGetDisplay failed ");
    }

    @Override
    public final void run() {
        synchronized (this.d.d) {
            if (this.b) {
                return;
            }
            ox4 ox4Var = this.d;
            ox4Var.c = this.a;
            ox4Var.I = true;
            try {
                a();
            } catch (Exception e) {
                if (!this.b) {
                    zf4.g(e, true);
                    bm.g3(new mx4(this, (byte) 0));
                }
            }
            this.d.i();
        }
    }
}

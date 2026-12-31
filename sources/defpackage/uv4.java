package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.GLUtils;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL10;
public final class uv4 extends Thread {
    public final SurfaceTexture a;
    public volatile boolean b;
    public boolean c;
    public final vv4 d;

    public uv4(vv4 vv4Var, SurfaceTexture surfaceTexture) {
        this.d = vv4Var;
        this.a = surfaceTexture;
    }

    public final void a() {
        int[] iArr;
        int i;
        boolean z;
        vv4 vv4Var;
        lv4 lv4Var;
        vv4 vv4Var2 = this.d;
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        vv4Var2.r = egl10;
        EGLDisplay eglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        vv4Var2.f = eglGetDisplay;
        EGLDisplay eGLDisplay = EGL10.EGL_NO_DISPLAY;
        EGL10 egl102 = vv4Var2.r;
        if (eglGetDisplay != eGLDisplay) {
            if (egl102.eglInitialize(eglGetDisplay, new int[2])) {
                int[] iArr2 = new int[1];
                EGLConfig[] eGLConfigArr = new EGLConfig[1];
                if (k44.l(vv4Var2.getContext()).h()) {
                    iArr = new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12344};
                } else {
                    iArr = new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12338, 1, 12337, vv4Var2.getMsaaSamples(), 12344};
                }
                vv4Var2.s = null;
                if (!k44.l(vv4Var2.getContext()).h() && vv4Var2.r.eglChooseConfig(vv4Var2.f, iArr, eGLConfigArr, 1, iArr2) && iArr2[0] != 0) {
                    vv4Var2.s = eGLConfigArr[0];
                } else if (vv4Var2.r.eglChooseConfig(vv4Var2.f, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12344}, eGLConfigArr, 1, iArr2)) {
                    if (iArr2[0] > 0) {
                        vv4Var2.s = eGLConfigArr[0];
                    }
                } else {
                    zw1.b(GLUtils.getEGLErrorString(vv4Var2.r.eglGetError()), "eglChooseConfig failed ");
                    return;
                }
                EGLConfig eGLConfig = vv4Var2.s;
                if (eGLConfig != null) {
                    if (vv4Var2.W == 4) {
                        i = 3;
                    } else {
                        i = 2;
                    }
                    EGL10 egl103 = vv4Var2.r;
                    EGLDisplay eGLDisplay2 = vv4Var2.f;
                    EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
                    EGLContext eglCreateContext = egl103.eglCreateContext(eGLDisplay2, eGLConfig, eGLContext, new int[]{12440, i, 12344});
                    vv4Var2.n = eglCreateContext;
                    if (eglCreateContext != null && eglCreateContext != eGLContext) {
                        vv4Var2.c();
                        vv4Var2.h = vv4Var2.r.eglCreateWindowSurface(vv4Var2.f, vv4Var2.s, vv4Var2.c, null);
                        vv4Var2.c();
                        EGLSurface eGLSurface = vv4Var2.h;
                        if (eGLSurface != null && eGLSurface != EGL10.EGL_NO_SURFACE) {
                            if (vv4Var2.r.eglMakeCurrent(vv4Var2.f, eGLSurface, eGLSurface, vv4Var2.n)) {
                                vv4Var2.c();
                                vv4Var2.w = (GL10) vv4Var2.n.getGL();
                                vv4Var2.c();
                            } else {
                                v8f.l(GLUtils.getEGLErrorString(vv4Var2.r.eglGetError()), "eglMakeCurrent failed ");
                                return;
                            }
                        } else {
                            int eglGetError = vv4Var2.r.eglGetError();
                            if (eglGetError == 12299) {
                                qe4.d("eglCreateWindowSurface returned EGL10.EGL_BAD_NATIVE_WINDOW");
                            } else {
                                v8f.l(GLUtils.getEGLErrorString(eglGetError), "eglCreateWindowSurface failed ");
                                return;
                            }
                        }
                        this.d.d();
                        long nanoTime = System.nanoTime();
                        while (!this.b) {
                            synchronized (this.d) {
                                if (this.d.L && (lv4Var = (vv4Var = this.d).b) != null) {
                                    vv4Var.f(lv4Var);
                                    this.d.L = false;
                                }
                            }
                            vv4 vv4Var3 = this.d;
                            if (vv4Var3.b != null && !vv4Var3.K) {
                                long nanoTime2 = System.nanoTime();
                                this.d.e(((float) (nanoTime2 - nanoTime)) / 1.0E9f);
                                if (!this.c) {
                                    this.c = true;
                                    pm.h3(new tv4(this, (byte) 1));
                                }
                                nanoTime = nanoTime2;
                            }
                            try {
                                vv4 vv4Var4 = this.d;
                                if (vv4Var4.b != null && !vv4Var4.K) {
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
                    scg.f(vv4Var2.r.eglGetError(), "eglCreateContext failed: ");
                    return;
                }
                tk4.h("eglConfig not initialized");
                return;
            }
            v8f.l(GLUtils.getEGLErrorString(vv4Var2.r.eglGetError()), "eglInitialize failed ");
            return;
        }
        v8f.l(GLUtils.getEGLErrorString(egl102.eglGetError()), "eglGetDisplay failed ");
    }

    @Override
    public final void run() {
        synchronized (this.d.d) {
            if (this.b) {
                return;
            }
            vv4 vv4Var = this.d;
            vv4Var.c = this.a;
            vv4Var.L = true;
            try {
                a();
            } catch (Exception e) {
                if (!this.b) {
                    qe4.g(e, true);
                    pm.h3(new tv4(this, (byte) 0));
                }
            }
            this.d.i();
        }
    }
}

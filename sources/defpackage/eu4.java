package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.GLUtils;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL10;
public final class eu4 extends Thread {
    public final SurfaceTexture a;
    public volatile boolean b;
    public boolean c;
    public final fu4 d;

    public eu4(fu4 fu4Var, SurfaceTexture surfaceTexture) {
        this.d = fu4Var;
        this.a = surfaceTexture;
    }

    public final void a() {
        int[] iArr;
        int i;
        boolean z;
        fu4 fu4Var;
        vt4 vt4Var;
        fu4 fu4Var2 = this.d;
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        fu4Var2.r = egl10;
        EGLDisplay eglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        fu4Var2.f = eglGetDisplay;
        EGLDisplay eGLDisplay = EGL10.EGL_NO_DISPLAY;
        EGL10 egl102 = fu4Var2.r;
        if (eglGetDisplay != eGLDisplay) {
            if (egl102.eglInitialize(eglGetDisplay, new int[2])) {
                int[] iArr2 = new int[1];
                EGLConfig[] eGLConfigArr = new EGLConfig[1];
                if (l34.l(fu4Var2.getContext()).h()) {
                    iArr = new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12344};
                } else {
                    iArr = new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12338, 1, 12337, fu4Var2.getMsaaSamples(), 12344};
                }
                fu4Var2.s = null;
                if (!l34.l(fu4Var2.getContext()).h() && fu4Var2.r.eglChooseConfig(fu4Var2.f, iArr, eGLConfigArr, 1, iArr2) && iArr2[0] != 0) {
                    fu4Var2.s = eGLConfigArr[0];
                } else if (fu4Var2.r.eglChooseConfig(fu4Var2.f, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12344}, eGLConfigArr, 1, iArr2)) {
                    if (iArr2[0] > 0) {
                        fu4Var2.s = eGLConfigArr[0];
                    }
                } else {
                    h22.c(GLUtils.getEGLErrorString(fu4Var2.r.eglGetError()), "eglChooseConfig failed ");
                    return;
                }
                EGLConfig eGLConfig = fu4Var2.s;
                if (eGLConfig != null) {
                    if (fu4Var2.T == 4) {
                        i = 3;
                    } else {
                        i = 2;
                    }
                    EGL10 egl103 = fu4Var2.r;
                    EGLDisplay eGLDisplay2 = fu4Var2.f;
                    EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
                    EGLContext eglCreateContext = egl103.eglCreateContext(eGLDisplay2, eGLConfig, eGLContext, new int[]{12440, i, 12344});
                    fu4Var2.n = eglCreateContext;
                    if (eglCreateContext != null && eglCreateContext != eGLContext) {
                        fu4Var2.c();
                        fu4Var2.h = fu4Var2.r.eglCreateWindowSurface(fu4Var2.f, fu4Var2.s, fu4Var2.c, null);
                        fu4Var2.c();
                        EGLSurface eGLSurface = fu4Var2.h;
                        if (eGLSurface != null && eGLSurface != EGL10.EGL_NO_SURFACE) {
                            if (fu4Var2.r.eglMakeCurrent(fu4Var2.f, eGLSurface, eGLSurface, fu4Var2.n)) {
                                fu4Var2.c();
                                fu4Var2.w = (GL10) fu4Var2.n.getGL();
                                fu4Var2.c();
                            } else {
                                wtb.p(GLUtils.getEGLErrorString(fu4Var2.r.eglGetError()), "eglMakeCurrent failed ");
                                return;
                            }
                        } else {
                            int eglGetError = fu4Var2.r.eglGetError();
                            if (eglGetError == 12299) {
                                yc4.d("eglCreateWindowSurface returned EGL10.EGL_BAD_NATIVE_WINDOW");
                            } else {
                                wtb.p(GLUtils.getEGLErrorString(eglGetError), "eglCreateWindowSurface failed ");
                                return;
                            }
                        }
                        this.d.d();
                        long nanoTime = System.nanoTime();
                        while (!this.b) {
                            synchronized (this.d) {
                                if (this.d.I && (vt4Var = (fu4Var = this.d).b) != null) {
                                    fu4Var.f(vt4Var);
                                    this.d.I = false;
                                }
                            }
                            fu4 fu4Var3 = this.d;
                            if (fu4Var3.b != null && !fu4Var3.H) {
                                long nanoTime2 = System.nanoTime();
                                this.d.e(((float) (nanoTime2 - nanoTime)) / 1.0E9f);
                                if (!this.c) {
                                    this.c = true;
                                    gl.d3(new du4(this, (byte) 1));
                                }
                                nanoTime = nanoTime2;
                            }
                            try {
                                fu4 fu4Var4 = this.d;
                                if (fu4Var4.b != null && !fu4Var4.H) {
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
                    m6d.e(fu4Var2.r.eglGetError(), "eglCreateContext failed: ");
                    return;
                }
                uj4.l("eglConfig not initialized");
                return;
            }
            wtb.p(GLUtils.getEGLErrorString(fu4Var2.r.eglGetError()), "eglInitialize failed ");
            return;
        }
        wtb.p(GLUtils.getEGLErrorString(egl102.eglGetError()), "eglGetDisplay failed ");
    }

    @Override
    public final void run() {
        synchronized (this.d.d) {
            if (this.b) {
                return;
            }
            fu4 fu4Var = this.d;
            fu4Var.c = this.a;
            fu4Var.I = true;
            try {
                a();
            } catch (Exception e) {
                if (!this.b) {
                    yc4.g(e, true);
                    gl.d3(new du4(this, (byte) 0));
                }
            }
            this.d.i();
        }
    }
}

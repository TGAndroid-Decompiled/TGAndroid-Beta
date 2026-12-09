package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.GLUtils;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL10;
public final class sw4 extends Thread {
    public final SurfaceTexture a;
    public volatile boolean b;
    public boolean c;
    public final tw4 d;

    public sw4(tw4 tw4Var, SurfaceTexture surfaceTexture) {
        this.d = tw4Var;
        this.a = surfaceTexture;
    }

    public final void a() {
        int[] iArr;
        int i;
        boolean z;
        tw4 tw4Var;
        jw4 jw4Var;
        tw4 tw4Var2 = this.d;
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        tw4Var2.r = egl10;
        EGLDisplay eglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        tw4Var2.f = eglGetDisplay;
        EGLDisplay eGLDisplay = EGL10.EGL_NO_DISPLAY;
        EGL10 egl102 = tw4Var2.r;
        if (eglGetDisplay != eGLDisplay) {
            if (egl102.eglInitialize(eglGetDisplay, new int[2])) {
                int[] iArr2 = new int[1];
                EGLConfig[] eGLConfigArr = new EGLConfig[1];
                if (o54.l(tw4Var2.getContext()).h()) {
                    iArr = new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12344};
                } else {
                    iArr = new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12338, 1, 12337, tw4Var2.getMsaaSamples(), 12344};
                }
                tw4Var2.s = null;
                if (!o54.l(tw4Var2.getContext()).h() && tw4Var2.r.eglChooseConfig(tw4Var2.f, iArr, eGLConfigArr, 1, iArr2) && iArr2[0] != 0) {
                    tw4Var2.s = eGLConfigArr[0];
                } else if (tw4Var2.r.eglChooseConfig(tw4Var2.f, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12344}, eGLConfigArr, 1, iArr2)) {
                    if (iArr2[0] > 0) {
                        tw4Var2.s = eGLConfigArr[0];
                    }
                } else {
                    t32.c(GLUtils.getEGLErrorString(tw4Var2.r.eglGetError()), "eglChooseConfig failed ");
                    return;
                }
                EGLConfig eGLConfig = tw4Var2.s;
                if (eGLConfig != null) {
                    if (tw4Var2.T == 4) {
                        i = 3;
                    } else {
                        i = 2;
                    }
                    EGL10 egl103 = tw4Var2.r;
                    EGLDisplay eGLDisplay2 = tw4Var2.f;
                    EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
                    EGLContext eglCreateContext = egl103.eglCreateContext(eGLDisplay2, eGLConfig, eGLContext, new int[]{12440, i, 12344});
                    tw4Var2.n = eglCreateContext;
                    if (eglCreateContext != null && eglCreateContext != eGLContext) {
                        tw4Var2.c();
                        tw4Var2.h = tw4Var2.r.eglCreateWindowSurface(tw4Var2.f, tw4Var2.s, tw4Var2.c, null);
                        tw4Var2.c();
                        EGLSurface eGLSurface = tw4Var2.h;
                        if (eGLSurface != null && eGLSurface != EGL10.EGL_NO_SURFACE) {
                            if (tw4Var2.r.eglMakeCurrent(tw4Var2.f, eGLSurface, eGLSurface, tw4Var2.n)) {
                                tw4Var2.c();
                                tw4Var2.w = (GL10) tw4Var2.n.getGL();
                                tw4Var2.c();
                            } else {
                                ffc.j(GLUtils.getEGLErrorString(tw4Var2.r.eglGetError()), "eglMakeCurrent failed ");
                                return;
                            }
                        } else {
                            int eglGetError = tw4Var2.r.eglGetError();
                            if (eglGetError == 12299) {
                                mf4.d("eglCreateWindowSurface returned EGL10.EGL_BAD_NATIVE_WINDOW");
                            } else {
                                ffc.j(GLUtils.getEGLErrorString(eglGetError), "eglCreateWindowSurface failed ");
                                return;
                            }
                        }
                        this.d.d();
                        long nanoTime = System.nanoTime();
                        while (!this.b) {
                            synchronized (this.d) {
                                if (this.d.I && (jw4Var = (tw4Var = this.d).b) != null) {
                                    tw4Var.f(jw4Var);
                                    this.d.I = false;
                                }
                            }
                            tw4 tw4Var3 = this.d;
                            if (tw4Var3.b != null && !tw4Var3.H) {
                                long nanoTime2 = System.nanoTime();
                                this.d.e(((float) (nanoTime2 - nanoTime)) / 1.0E9f);
                                if (!this.c) {
                                    this.c = true;
                                    bm.f3(new rw4(this, (byte) 1));
                                }
                                nanoTime = nanoTime2;
                            }
                            try {
                                tw4 tw4Var4 = this.d;
                                if (tw4Var4.b != null && !tw4Var4.H) {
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
                    c9d.g(tw4Var2.r.eglGetError(), "eglCreateContext failed: ");
                    return;
                }
                ul4.j("eglConfig not initialized");
                return;
            }
            ffc.j(GLUtils.getEGLErrorString(tw4Var2.r.eglGetError()), "eglInitialize failed ");
            return;
        }
        ffc.j(GLUtils.getEGLErrorString(egl102.eglGetError()), "eglGetDisplay failed ");
    }

    @Override
    public final void run() {
        synchronized (this.d.d) {
            if (this.b) {
                return;
            }
            tw4 tw4Var = this.d;
            tw4Var.c = this.a;
            tw4Var.I = true;
            try {
                a();
            } catch (Exception e) {
                if (!this.b) {
                    mf4.g(e, true);
                    bm.f3(new rw4(this, (byte) 0));
                }
            }
            this.d.i();
        }
    }
}

package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.GLUtils;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL10;
public final class ju4 extends Thread {
    public final SurfaceTexture a;
    public volatile boolean b;
    public boolean c;
    public final ku4 d;

    public ju4(ku4 ku4Var, SurfaceTexture surfaceTexture) {
        this.d = ku4Var;
        this.a = surfaceTexture;
    }

    public final void a() {
        int[] iArr;
        int i;
        boolean z;
        ku4 ku4Var;
        au4 au4Var;
        ku4 ku4Var2 = this.d;
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        ku4Var2.r = egl10;
        EGLDisplay eglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        ku4Var2.f = eglGetDisplay;
        EGLDisplay eGLDisplay = EGL10.EGL_NO_DISPLAY;
        EGL10 egl102 = ku4Var2.r;
        if (eglGetDisplay != eGLDisplay) {
            if (egl102.eglInitialize(eglGetDisplay, new int[2])) {
                int[] iArr2 = new int[1];
                EGLConfig[] eGLConfigArr = new EGLConfig[1];
                if (h44.l(ku4Var2.getContext()).h()) {
                    iArr = new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12344};
                } else {
                    iArr = new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12338, 1, 12337, ku4Var2.getMsaaSamples(), 12344};
                }
                ku4Var2.s = null;
                if (!h44.l(ku4Var2.getContext()).h() && ku4Var2.r.eglChooseConfig(ku4Var2.f, iArr, eGLConfigArr, 1, iArr2) && iArr2[0] != 0) {
                    ku4Var2.s = eGLConfigArr[0];
                } else if (ku4Var2.r.eglChooseConfig(ku4Var2.f, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12344}, eGLConfigArr, 1, iArr2)) {
                    if (iArr2[0] > 0) {
                        ku4Var2.s = eGLConfigArr[0];
                    }
                } else {
                    d32.e(GLUtils.getEGLErrorString(ku4Var2.r.eglGetError()), "eglChooseConfig failed ");
                    return;
                }
                EGLConfig eGLConfig = ku4Var2.s;
                if (eGLConfig != null) {
                    if (ku4Var2.T == 4) {
                        i = 3;
                    } else {
                        i = 2;
                    }
                    EGL10 egl103 = ku4Var2.r;
                    EGLDisplay eGLDisplay2 = ku4Var2.f;
                    EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
                    EGLContext eglCreateContext = egl103.eglCreateContext(eGLDisplay2, eGLConfig, eGLContext, new int[]{12440, i, 12344});
                    ku4Var2.n = eglCreateContext;
                    if (eglCreateContext != null && eglCreateContext != eGLContext) {
                        ku4Var2.c();
                        ku4Var2.h = ku4Var2.r.eglCreateWindowSurface(ku4Var2.f, ku4Var2.s, ku4Var2.c, null);
                        ku4Var2.c();
                        EGLSurface eGLSurface = ku4Var2.h;
                        if (eGLSurface != null && eGLSurface != EGL10.EGL_NO_SURFACE) {
                            if (ku4Var2.r.eglMakeCurrent(ku4Var2.f, eGLSurface, eGLSurface, ku4Var2.n)) {
                                ku4Var2.c();
                                ku4Var2.w = (GL10) ku4Var2.n.getGL();
                                ku4Var2.c();
                            } else {
                                xjc.e(GLUtils.getEGLErrorString(ku4Var2.r.eglGetError()), "eglMakeCurrent failed ");
                                return;
                            }
                        } else {
                            int eglGetError = ku4Var2.r.eglGetError();
                            if (eglGetError == 12299) {
                                fd4.d("eglCreateWindowSurface returned EGL10.EGL_BAD_NATIVE_WINDOW");
                            } else {
                                xjc.e(GLUtils.getEGLErrorString(eglGetError), "eglCreateWindowSurface failed ");
                                return;
                            }
                        }
                        this.d.d();
                        long nanoTime = System.nanoTime();
                        while (!this.b) {
                            synchronized (this.d) {
                                if (this.d.I && (au4Var = (ku4Var = this.d).b) != null) {
                                    ku4Var.f(au4Var);
                                    this.d.I = false;
                                }
                            }
                            ku4 ku4Var3 = this.d;
                            if (ku4Var3.b != null && !ku4Var3.H) {
                                long nanoTime2 = System.nanoTime();
                                this.d.e(((float) (nanoTime2 - nanoTime)) / 1.0E9f);
                                if (!this.c) {
                                    this.c = true;
                                    hm.c3(new iu4(this, (byte) 1));
                                }
                                nanoTime = nanoTime2;
                            }
                            try {
                                ku4 ku4Var4 = this.d;
                                if (ku4Var4.b != null && !ku4Var4.H) {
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
                    w3d.g(ku4Var2.r.eglGetError(), "eglCreateContext failed: ");
                    return;
                }
                qj4.k("eglConfig not initialized");
                return;
            }
            xjc.e(GLUtils.getEGLErrorString(ku4Var2.r.eglGetError()), "eglInitialize failed ");
            return;
        }
        xjc.e(GLUtils.getEGLErrorString(egl102.eglGetError()), "eglGetDisplay failed ");
    }

    @Override
    public final void run() {
        synchronized (this.d.d) {
            if (this.b) {
                return;
            }
            ku4 ku4Var = this.d;
            ku4Var.c = this.a;
            ku4Var.I = true;
            try {
                a();
            } catch (Exception e) {
                if (!this.b) {
                    fd4.g(e, true);
                    hm.c3(new iu4(this, (byte) 0));
                }
            }
            this.d.i();
        }
    }
}

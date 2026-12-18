package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.GLUtils;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL10;
public final class l15 extends Thread {
    public final SurfaceTexture a;
    public volatile boolean b;
    public boolean c;
    public final m15 d;

    public l15(m15 m15Var, SurfaceTexture surfaceTexture) {
        this.d = m15Var;
        this.a = surfaceTexture;
    }

    public final void a() {
        int[] iArr;
        int i;
        boolean z;
        m15 m15Var;
        b15 b15Var;
        m15 m15Var2 = this.d;
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        m15Var2.r = egl10;
        EGLDisplay eglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        m15Var2.f = eglGetDisplay;
        EGLDisplay eGLDisplay = EGL10.EGL_NO_DISPLAY;
        EGL10 egl102 = m15Var2.r;
        if (eglGetDisplay != eGLDisplay) {
            if (egl102.eglInitialize(eglGetDisplay, new int[2])) {
                int[] iArr2 = new int[1];
                EGLConfig[] eGLConfigArr = new EGLConfig[1];
                if (w84.l(m15Var2.getContext()).i()) {
                    iArr = new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12344};
                } else {
                    iArr = new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12338, 1, 12337, m15Var2.getMsaaSamples(), 12344};
                }
                m15Var2.s = null;
                if (!w84.l(m15Var2.getContext()).i() && m15Var2.r.eglChooseConfig(m15Var2.f, iArr, eGLConfigArr, 1, iArr2) && iArr2[0] != 0) {
                    m15Var2.s = eGLConfigArr[0];
                } else if (m15Var2.r.eglChooseConfig(m15Var2.f, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12344}, eGLConfigArr, 1, iArr2)) {
                    if (iArr2[0] > 0) {
                        m15Var2.s = eGLConfigArr[0];
                    }
                } else {
                    dz1.c(GLUtils.getEGLErrorString(m15Var2.r.eglGetError()), "eglChooseConfig failed ");
                    return;
                }
                EGLConfig eGLConfig = m15Var2.s;
                if (eGLConfig != null) {
                    if (m15Var2.W == 4) {
                        i = 3;
                    } else {
                        i = 2;
                    }
                    EGL10 egl103 = m15Var2.r;
                    EGLDisplay eGLDisplay2 = m15Var2.f;
                    EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
                    EGLContext eglCreateContext = egl103.eglCreateContext(eGLDisplay2, eGLConfig, eGLContext, new int[]{12440, i, 12344});
                    m15Var2.n = eglCreateContext;
                    if (eglCreateContext != null && eglCreateContext != eGLContext) {
                        m15Var2.c();
                        m15Var2.h = m15Var2.r.eglCreateWindowSurface(m15Var2.f, m15Var2.s, m15Var2.c, null);
                        m15Var2.c();
                        EGLSurface eGLSurface = m15Var2.h;
                        if (eGLSurface != null && eGLSurface != EGL10.EGL_NO_SURFACE) {
                            if (m15Var2.r.eglMakeCurrent(m15Var2.f, eGLSurface, eGLSurface, m15Var2.n)) {
                                m15Var2.c();
                                m15Var2.w = (GL10) m15Var2.n.getGL();
                                m15Var2.c();
                            } else {
                                nhc.q(GLUtils.getEGLErrorString(m15Var2.r.eglGetError()), "eglMakeCurrent failed ");
                                return;
                            }
                        } else {
                            int eglGetError = m15Var2.r.eglGetError();
                            if (eglGetError == 12299) {
                                pj4.d("eglCreateWindowSurface returned EGL10.EGL_BAD_NATIVE_WINDOW");
                            } else {
                                nhc.q(GLUtils.getEGLErrorString(eglGetError), "eglCreateWindowSurface failed ");
                                return;
                            }
                        }
                        this.d.d();
                        long nanoTime = System.nanoTime();
                        while (!this.b) {
                            synchronized (this.d) {
                                if (this.d.L && (b15Var = (m15Var = this.d).b) != null) {
                                    m15Var.f(b15Var);
                                    this.d.L = false;
                                }
                            }
                            m15 m15Var3 = this.d;
                            if (m15Var3.b != null && !m15Var3.K) {
                                long nanoTime2 = System.nanoTime();
                                this.d.e(((float) (nanoTime2 - nanoTime)) / 1.0E9f);
                                if (!this.c) {
                                    this.c = true;
                                    cm.f3(new k15(this, (byte) 1));
                                }
                                nanoTime = nanoTime2;
                            }
                            try {
                                m15 m15Var4 = this.d;
                                if (m15Var4.b != null && !m15Var4.K) {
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
                    hpd.f(m15Var2.r.eglGetError(), "eglCreateContext failed: ");
                    return;
                }
                cq4.i("eglConfig not initialized");
                return;
            }
            nhc.q(GLUtils.getEGLErrorString(m15Var2.r.eglGetError()), "eglInitialize failed ");
            return;
        }
        nhc.q(GLUtils.getEGLErrorString(egl102.eglGetError()), "eglGetDisplay failed ");
    }

    @Override
    public final void run() {
        synchronized (this.d.d) {
            if (this.b) {
                return;
            }
            m15 m15Var = this.d;
            m15Var.c = this.a;
            m15Var.L = true;
            try {
                a();
            } catch (Exception e) {
                if (!this.b) {
                    pj4.g(e, true);
                    cm.f3(new k15(this, (byte) 0));
                }
            }
            this.d.i();
        }
    }
}

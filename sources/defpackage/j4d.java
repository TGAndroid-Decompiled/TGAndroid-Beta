package defpackage;

import android.graphics.Matrix;
import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import org.webrtc.GlUtil;
import org.webrtc.Logging;
import org.webrtc.VideoFrame;
public final class j4d implements Runnable {
    public final byte a;
    public final m4d b;

    public j4d(m4d m4dVar, byte b) {
        this.a = b;
        this.b = m4dVar;
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        int rotatedWidth;
        int rotatedHeight;
        float f;
        float f2;
        float f3;
        float f4;
        boolean z3;
        EGLSurface eGLSurface;
        byte b = this.a;
        m4d m4dVar = this.b;
        switch (b) {
            case 0:
                synchronized (m4dVar.y) {
                    VideoFrame videoFrame = m4dVar.H;
                    if (videoFrame != null) {
                        m4dVar.H = null;
                        h4d h4dVar = m4dVar.r;
                        if (h4dVar != null && h4dVar.hasSurface()) {
                            synchronized (m4dVar.f) {
                                long j = m4dVar.n;
                                if (j != Long.MAX_VALUE) {
                                    if (j > 0) {
                                        long nanoTime = System.nanoTime();
                                        long j2 = m4dVar.h;
                                        if (nanoTime >= j2) {
                                            long j3 = j2 + m4dVar.n;
                                            m4dVar.h = j3;
                                            m4dVar.h = Math.max(j3, nanoTime);
                                        }
                                    }
                                    z = true;
                                }
                                z = false;
                            }
                            System.nanoTime();
                            if (Math.abs(m4dVar.L) != 90 && Math.abs(m4dVar.L) != 270) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            if (z2) {
                                rotatedWidth = videoFrame.getRotatedHeight();
                            } else {
                                rotatedWidth = videoFrame.getRotatedWidth();
                            }
                            float f5 = rotatedWidth;
                            if (z2) {
                                rotatedHeight = videoFrame.getRotatedWidth();
                            } else {
                                rotatedHeight = videoFrame.getRotatedHeight();
                            }
                            float f6 = f5 / rotatedHeight;
                            synchronized (m4dVar.I) {
                                f = m4dVar.J;
                                if (f == 0.0f) {
                                    f = f6;
                                }
                            }
                            if (f6 > f) {
                                f3 = f / f6;
                                f2 = 1.0f;
                            } else {
                                f2 = f6 / f;
                                f3 = 1.0f;
                            }
                            m4dVar.x.reset();
                            m4dVar.x.preTranslate(0.5f, 0.5f);
                            m4dVar.x.preRotate(m4dVar.L);
                            Matrix matrix = m4dVar.x;
                            if (m4dVar.K) {
                                f4 = -1.0f;
                            } else {
                                f4 = 1.0f;
                            }
                            matrix.preScale(f4, 1.0f);
                            m4dVar.x.preScale(f3, f2);
                            m4dVar.x.preTranslate(-0.5f, -0.5f);
                            if (z) {
                                try {
                                    try {
                                        m4dVar.s.a(videoFrame, m4dVar.w, m4dVar.x, m4dVar.r.surfaceWidth(), m4dVar.r.surfaceHeight(), z2, false);
                                        h4d h4dVar2 = m4dVar.r;
                                        EGLSurface eGLSurface2 = h4dVar2.e;
                                        if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (z3) {
                                            h4dVar2.c(eGLSurface2);
                                            m4dVar.s.a(videoFrame, m4dVar.w, m4dVar.x, m4dVar.r.surfaceWidth(), m4dVar.r.surfaceHeight(), z2, true);
                                            m4dVar.r.e(true);
                                            m4dVar.r.makeCurrent();
                                        }
                                        System.nanoTime();
                                        m4dVar.r.e(false);
                                        if (!m4dVar.a) {
                                            m4dVar.a = true;
                                            cm.f3(new stb((k5c) m4dVar, (byte) 12));
                                        }
                                    } catch (GlUtil.GlOutOfMemoryException e) {
                                        Logging.e("VoIPEglRenderer", m4dVar.b + "Error while drawing frame", e);
                                        m4dVar.w.d();
                                        k7d k7dVar = m4dVar.s;
                                        j7d j7dVar = k7dVar.d;
                                        j7dVar.a = null;
                                        int[] iArr = j7dVar.b;
                                        if (iArr != null) {
                                            GLES20.glDeleteTextures(3, iArr, 0);
                                            j7dVar.b = null;
                                        }
                                        k7dVar.e = null;
                                        m4dVar.M.release();
                                    }
                                } finally {
                                    videoFrame.release();
                                }
                            }
                            m4dVar.d(z);
                            return;
                        }
                        m4dVar.c("Dropping frame - No surface");
                        return;
                    }
                    return;
                }
            default:
                h4d h4dVar3 = m4dVar.r;
                if (h4dVar3 != null && h4dVar3.hasSurface()) {
                    m4dVar.c("clearSurface");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    m4dVar.r.e(false);
                }
                h4d h4dVar4 = m4dVar.r;
                if (h4dVar4 != null && (eGLSurface = h4dVar4.e) != EGL14.EGL_NO_SURFACE) {
                    h4dVar4.c(eGLSurface);
                    m4dVar.c("clearSurface in background");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    m4dVar.r.e(true);
                    m4dVar.r.makeCurrent();
                    return;
                }
                return;
        }
    }
}

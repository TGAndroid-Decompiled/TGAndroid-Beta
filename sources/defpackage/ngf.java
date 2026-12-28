package defpackage;

import android.graphics.Matrix;
import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import org.webrtc.GlUtil;
import org.webrtc.Logging;
import org.webrtc.VideoFrame;
public final class ngf implements Runnable {
    public final byte a;
    public final qgf b;

    public ngf(qgf qgfVar, byte b) {
        this.a = b;
        this.b = qgfVar;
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
        qgf qgfVar = this.b;
        switch (b) {
            case 0:
                synchronized (qgfVar.y) {
                    VideoFrame videoFrame = qgfVar.H;
                    if (videoFrame != null) {
                        qgfVar.H = null;
                        mgf mgfVar = qgfVar.r;
                        if (mgfVar != null && mgfVar.hasSurface()) {
                            synchronized (qgfVar.f) {
                                long j = qgfVar.n;
                                if (j != Long.MAX_VALUE) {
                                    if (j > 0) {
                                        long nanoTime = System.nanoTime();
                                        long j2 = qgfVar.h;
                                        if (nanoTime >= j2) {
                                            long j3 = j2 + qgfVar.n;
                                            qgfVar.h = j3;
                                            qgfVar.h = Math.max(j3, nanoTime);
                                        }
                                    }
                                    z = true;
                                }
                                z = false;
                            }
                            System.nanoTime();
                            if (Math.abs(qgfVar.L) != 90 && Math.abs(qgfVar.L) != 270) {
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
                            synchronized (qgfVar.I) {
                                f = qgfVar.J;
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
                            qgfVar.x.reset();
                            qgfVar.x.preTranslate(0.5f, 0.5f);
                            qgfVar.x.preRotate(qgfVar.L);
                            Matrix matrix = qgfVar.x;
                            if (qgfVar.K) {
                                f4 = -1.0f;
                            } else {
                                f4 = 1.0f;
                            }
                            matrix.preScale(f4, 1.0f);
                            qgfVar.x.preScale(f3, f2);
                            qgfVar.x.preTranslate(-0.5f, -0.5f);
                            if (z) {
                                try {
                                    try {
                                        qgfVar.s.a(videoFrame, qgfVar.w, qgfVar.x, qgfVar.r.surfaceWidth(), qgfVar.r.surfaceHeight(), z2, false);
                                        mgf mgfVar2 = qgfVar.r;
                                        EGLSurface eGLSurface2 = mgfVar2.e;
                                        if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (z3) {
                                            mgfVar2.c(eGLSurface2);
                                            qgfVar.s.a(videoFrame, qgfVar.w, qgfVar.x, qgfVar.r.surfaceWidth(), qgfVar.r.surfaceHeight(), z2, true);
                                            qgfVar.r.e(true);
                                            qgfVar.r.makeCurrent();
                                        }
                                        System.nanoTime();
                                        qgfVar.r.e(false);
                                        if (!qgfVar.a) {
                                            qgfVar.a = true;
                                            nm.h3(new ghb((cie) qgfVar, (byte) 18));
                                        }
                                    } catch (GlUtil.GlOutOfMemoryException e) {
                                        Logging.e("VoIPEglRenderer", qgfVar.b + "Error while drawing frame", e);
                                        qgfVar.w.d();
                                        pjf pjfVar = qgfVar.s;
                                        ojf ojfVar = pjfVar.d;
                                        ojfVar.a = null;
                                        int[] iArr = ojfVar.b;
                                        if (iArr != null) {
                                            GLES20.glDeleteTextures(3, iArr, 0);
                                            ojfVar.b = null;
                                        }
                                        pjfVar.e = null;
                                        qgfVar.M.release();
                                    }
                                } finally {
                                    videoFrame.release();
                                }
                            }
                            qgfVar.d(z);
                            return;
                        }
                        qgfVar.c("Dropping frame - No surface");
                        return;
                    }
                    return;
                }
            default:
                mgf mgfVar3 = qgfVar.r;
                if (mgfVar3 != null && mgfVar3.hasSurface()) {
                    qgfVar.c("clearSurface");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    qgfVar.r.e(false);
                }
                mgf mgfVar4 = qgfVar.r;
                if (mgfVar4 != null && (eGLSurface = mgfVar4.e) != EGL14.EGL_NO_SURFACE) {
                    mgfVar4.c(eGLSurface);
                    qgfVar.c("clearSurface in background");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    qgfVar.r.e(true);
                    qgfVar.r.makeCurrent();
                    return;
                }
                return;
        }
    }
}

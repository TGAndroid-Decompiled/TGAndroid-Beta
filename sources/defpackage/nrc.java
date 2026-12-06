package defpackage;

import android.graphics.Matrix;
import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import org.webrtc.GlUtil;
import org.webrtc.Logging;
import org.webrtc.VideoFrame;
public final class nrc implements Runnable {
    public final byte a;
    public final qrc b;

    public nrc(qrc qrcVar, byte b) {
        this.a = b;
        this.b = qrcVar;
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
        qrc qrcVar = this.b;
        switch (b) {
            case 0:
                synchronized (qrcVar.y) {
                    VideoFrame videoFrame = qrcVar.E;
                    if (videoFrame != null) {
                        qrcVar.E = null;
                        lrc lrcVar = qrcVar.r;
                        if (lrcVar != null && lrcVar.hasSurface()) {
                            synchronized (qrcVar.f) {
                                long j = qrcVar.n;
                                if (j != Long.MAX_VALUE) {
                                    if (j > 0) {
                                        long nanoTime = System.nanoTime();
                                        long j2 = qrcVar.h;
                                        if (nanoTime >= j2) {
                                            long j3 = j2 + qrcVar.n;
                                            qrcVar.h = j3;
                                            qrcVar.h = Math.max(j3, nanoTime);
                                        }
                                    }
                                    z = true;
                                }
                                z = false;
                            }
                            System.nanoTime();
                            if (Math.abs(qrcVar.I) != 90 && Math.abs(qrcVar.I) != 270) {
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
                            synchronized (qrcVar.F) {
                                f = qrcVar.G;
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
                            qrcVar.x.reset();
                            qrcVar.x.preTranslate(0.5f, 0.5f);
                            qrcVar.x.preRotate(qrcVar.I);
                            Matrix matrix = qrcVar.x;
                            if (qrcVar.H) {
                                f4 = -1.0f;
                            } else {
                                f4 = 1.0f;
                            }
                            matrix.preScale(f4, 1.0f);
                            qrcVar.x.preScale(f3, f2);
                            qrcVar.x.preTranslate(-0.5f, -0.5f);
                            if (z) {
                                try {
                                    try {
                                        qrcVar.s.a(videoFrame, qrcVar.w, qrcVar.x, qrcVar.r.surfaceWidth(), qrcVar.r.surfaceHeight(), z2, false);
                                        lrc lrcVar2 = qrcVar.r;
                                        EGLSurface eGLSurface2 = lrcVar2.e;
                                        if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (z3) {
                                            lrcVar2.c(eGLSurface2);
                                            qrcVar.s.a(videoFrame, qrcVar.w, qrcVar.x, qrcVar.r.surfaceWidth(), qrcVar.r.surfaceHeight(), z2, true);
                                            qrcVar.r.e(true);
                                            qrcVar.r.makeCurrent();
                                        }
                                        System.nanoTime();
                                        qrcVar.r.e(false);
                                        if (!qrcVar.a) {
                                            qrcVar.a = true;
                                            ul.e3(new rcb((sub) qrcVar, (byte) 29));
                                        }
                                    } catch (GlUtil.GlOutOfMemoryException e) {
                                        Logging.e("VoIPEglRenderer", qrcVar.b + "Error while drawing frame", e);
                                        qrcVar.w.d();
                                        muc mucVar = qrcVar.s;
                                        luc lucVar = mucVar.d;
                                        lucVar.a = null;
                                        int[] iArr = lucVar.b;
                                        if (iArr != null) {
                                            GLES20.glDeleteTextures(3, iArr, 0);
                                            lucVar.b = null;
                                        }
                                        mucVar.e = null;
                                        qrcVar.J.release();
                                    }
                                } finally {
                                    videoFrame.release();
                                }
                            }
                            qrcVar.d(z);
                            return;
                        }
                        qrcVar.c("Dropping frame - No surface");
                        return;
                    }
                    return;
                }
            default:
                lrc lrcVar3 = qrcVar.r;
                if (lrcVar3 != null && lrcVar3.hasSurface()) {
                    qrcVar.c("clearSurface");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    qrcVar.r.e(false);
                }
                lrc lrcVar4 = qrcVar.r;
                if (lrcVar4 != null && (eGLSurface = lrcVar4.e) != EGL14.EGL_NO_SURFACE) {
                    lrcVar4.c(eGLSurface);
                    qrcVar.c("clearSurface in background");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    qrcVar.r.e(true);
                    qrcVar.r.makeCurrent();
                    return;
                }
                return;
        }
    }
}

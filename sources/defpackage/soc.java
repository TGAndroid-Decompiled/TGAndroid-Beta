package defpackage;

import android.graphics.Matrix;
import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import org.webrtc.GlUtil;
import org.webrtc.Logging;
import org.webrtc.VideoFrame;
public final class soc implements Runnable {
    public final byte a;
    public final voc b;

    public soc(voc vocVar, byte b) {
        this.a = b;
        this.b = vocVar;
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
        voc vocVar = this.b;
        switch (b) {
            case 0:
                synchronized (vocVar.y) {
                    VideoFrame videoFrame = vocVar.E;
                    if (videoFrame != null) {
                        vocVar.E = null;
                        qoc qocVar = vocVar.r;
                        if (qocVar != null && qocVar.hasSurface()) {
                            synchronized (vocVar.f) {
                                long j = vocVar.n;
                                if (j != Long.MAX_VALUE) {
                                    if (j > 0) {
                                        long nanoTime = System.nanoTime();
                                        long j2 = vocVar.h;
                                        if (nanoTime >= j2) {
                                            long j3 = j2 + vocVar.n;
                                            vocVar.h = j3;
                                            vocVar.h = Math.max(j3, nanoTime);
                                        }
                                    }
                                    z = true;
                                }
                                z = false;
                            }
                            System.nanoTime();
                            if (Math.abs(vocVar.I) != 90 && Math.abs(vocVar.I) != 270) {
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
                            synchronized (vocVar.F) {
                                f = vocVar.G;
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
                            vocVar.x.reset();
                            vocVar.x.preTranslate(0.5f, 0.5f);
                            vocVar.x.preRotate(vocVar.I);
                            Matrix matrix = vocVar.x;
                            if (vocVar.H) {
                                f4 = -1.0f;
                            } else {
                                f4 = 1.0f;
                            }
                            matrix.preScale(f4, 1.0f);
                            vocVar.x.preScale(f3, f2);
                            vocVar.x.preTranslate(-0.5f, -0.5f);
                            if (z) {
                                try {
                                    try {
                                        vocVar.s.a(videoFrame, vocVar.w, vocVar.x, vocVar.r.surfaceWidth(), vocVar.r.surfaceHeight(), z2, false);
                                        qoc qocVar2 = vocVar.r;
                                        EGLSurface eGLSurface2 = qocVar2.e;
                                        if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (z3) {
                                            qocVar2.c(eGLSurface2);
                                            vocVar.s.a(videoFrame, vocVar.w, vocVar.x, vocVar.r.surfaceWidth(), vocVar.r.surfaceHeight(), z2, true);
                                            vocVar.r.e(true);
                                            vocVar.r.makeCurrent();
                                        }
                                        System.nanoTime();
                                        vocVar.r.e(false);
                                        if (!vocVar.a) {
                                            vocVar.a = true;
                                            gl.d3(new ubb((dsb) vocVar, (byte) 23));
                                        }
                                    } catch (GlUtil.GlOutOfMemoryException e) {
                                        Logging.e("VoIPEglRenderer", vocVar.b + "Error while drawing frame", e);
                                        vocVar.w.d();
                                        trc trcVar = vocVar.s;
                                        src srcVar = trcVar.d;
                                        srcVar.a = null;
                                        int[] iArr = srcVar.b;
                                        if (iArr != null) {
                                            GLES20.glDeleteTextures(3, iArr, 0);
                                            srcVar.b = null;
                                        }
                                        trcVar.e = null;
                                        vocVar.J.release();
                                    }
                                } finally {
                                    videoFrame.release();
                                }
                            }
                            vocVar.d(z);
                            return;
                        }
                        vocVar.c("Dropping frame - No surface");
                        return;
                    }
                    return;
                }
            default:
                qoc qocVar3 = vocVar.r;
                if (qocVar3 != null && qocVar3.hasSurface()) {
                    vocVar.c("clearSurface");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    vocVar.r.e(false);
                }
                qoc qocVar4 = vocVar.r;
                if (qocVar4 != null && (eGLSurface = qocVar4.e) != EGL14.EGL_NO_SURFACE) {
                    qocVar4.c(eGLSurface);
                    vocVar.c("clearSurface in background");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    vocVar.r.e(true);
                    vocVar.r.makeCurrent();
                    return;
                }
                return;
        }
    }
}

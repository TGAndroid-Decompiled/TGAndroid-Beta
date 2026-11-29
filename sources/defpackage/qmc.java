package defpackage;

import android.graphics.Matrix;
import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import org.webrtc.GlUtil;
import org.webrtc.Logging;
import org.webrtc.VideoFrame;
public final class qmc implements Runnable {
    public final byte a;
    public final tmc b;

    public qmc(tmc tmcVar, byte b) {
        this.a = b;
        this.b = tmcVar;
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
        tmc tmcVar = this.b;
        switch (b) {
            case 0:
                synchronized (tmcVar.y) {
                    VideoFrame videoFrame = tmcVar.E;
                    if (videoFrame != null) {
                        tmcVar.E = null;
                        pmc pmcVar = tmcVar.r;
                        if (pmcVar != null && pmcVar.hasSurface()) {
                            synchronized (tmcVar.f) {
                                long j = tmcVar.n;
                                if (j != Long.MAX_VALUE) {
                                    if (j > 0) {
                                        long nanoTime = System.nanoTime();
                                        long j2 = tmcVar.h;
                                        if (nanoTime >= j2) {
                                            long j3 = j2 + tmcVar.n;
                                            tmcVar.h = j3;
                                            tmcVar.h = Math.max(j3, nanoTime);
                                        }
                                    }
                                    z = true;
                                }
                                z = false;
                            }
                            System.nanoTime();
                            if (Math.abs(tmcVar.I) != 90 && Math.abs(tmcVar.I) != 270) {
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
                            synchronized (tmcVar.F) {
                                f = tmcVar.G;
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
                            tmcVar.x.reset();
                            tmcVar.x.preTranslate(0.5f, 0.5f);
                            tmcVar.x.preRotate(tmcVar.I);
                            Matrix matrix = tmcVar.x;
                            if (tmcVar.H) {
                                f4 = -1.0f;
                            } else {
                                f4 = 1.0f;
                            }
                            matrix.preScale(f4, 1.0f);
                            tmcVar.x.preScale(f3, f2);
                            tmcVar.x.preTranslate(-0.5f, -0.5f);
                            if (z) {
                                try {
                                    try {
                                        tmcVar.s.a(videoFrame, tmcVar.w, tmcVar.x, tmcVar.r.surfaceWidth(), tmcVar.r.surfaceHeight(), z2, false);
                                        pmc pmcVar2 = tmcVar.r;
                                        EGLSurface eGLSurface2 = pmcVar2.e;
                                        if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (z3) {
                                            pmcVar2.c(eGLSurface2);
                                            tmcVar.s.a(videoFrame, tmcVar.w, tmcVar.x, tmcVar.r.surfaceWidth(), tmcVar.r.surfaceHeight(), z2, true);
                                            tmcVar.r.e(true);
                                            tmcVar.r.makeCurrent();
                                        }
                                        System.nanoTime();
                                        tmcVar.r.e(false);
                                        if (!tmcVar.a) {
                                            tmcVar.a = true;
                                            hm.c3(new bab((bqb) tmcVar, (byte) 22));
                                        }
                                    } catch (GlUtil.GlOutOfMemoryException e) {
                                        Logging.e("VoIPEglRenderer", tmcVar.b + "Error while drawing frame", e);
                                        tmcVar.w.d();
                                        qpc qpcVar = tmcVar.s;
                                        ppc ppcVar = qpcVar.d;
                                        ppcVar.a = null;
                                        int[] iArr = ppcVar.b;
                                        if (iArr != null) {
                                            GLES20.glDeleteTextures(3, iArr, 0);
                                            ppcVar.b = null;
                                        }
                                        qpcVar.e = null;
                                        tmcVar.J.release();
                                    }
                                } finally {
                                    videoFrame.release();
                                }
                            }
                            tmcVar.d(z);
                            return;
                        }
                        tmcVar.c("Dropping frame - No surface");
                        return;
                    }
                    return;
                }
            default:
                pmc pmcVar3 = tmcVar.r;
                if (pmcVar3 != null && pmcVar3.hasSurface()) {
                    tmcVar.c("clearSurface");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    tmcVar.r.e(false);
                }
                pmc pmcVar4 = tmcVar.r;
                if (pmcVar4 != null && (eGLSurface = pmcVar4.e) != EGL14.EGL_NO_SURFACE) {
                    pmcVar4.c(eGLSurface);
                    tmcVar.c("clearSurface in background");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    tmcVar.r.e(true);
                    tmcVar.r.makeCurrent();
                    return;
                }
                return;
        }
    }
}

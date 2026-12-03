package defpackage;

import android.graphics.Matrix;
import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import org.webrtc.GlUtil;
import org.webrtc.Logging;
import org.webrtc.VideoFrame;
public final class ppc implements Runnable {
    public final byte a;
    public final spc b;

    public ppc(spc spcVar, byte b) {
        this.a = b;
        this.b = spcVar;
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
        spc spcVar = this.b;
        switch (b) {
            case 0:
                synchronized (spcVar.y) {
                    VideoFrame videoFrame = spcVar.E;
                    if (videoFrame != null) {
                        spcVar.E = null;
                        opc opcVar = spcVar.r;
                        if (opcVar != null && opcVar.hasSurface()) {
                            synchronized (spcVar.f) {
                                long j = spcVar.n;
                                if (j != Long.MAX_VALUE) {
                                    if (j > 0) {
                                        long nanoTime = System.nanoTime();
                                        long j2 = spcVar.h;
                                        if (nanoTime >= j2) {
                                            long j3 = j2 + spcVar.n;
                                            spcVar.h = j3;
                                            spcVar.h = Math.max(j3, nanoTime);
                                        }
                                    }
                                    z = true;
                                }
                                z = false;
                            }
                            System.nanoTime();
                            if (Math.abs(spcVar.I) != 90 && Math.abs(spcVar.I) != 270) {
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
                            synchronized (spcVar.F) {
                                f = spcVar.G;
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
                            spcVar.x.reset();
                            spcVar.x.preTranslate(0.5f, 0.5f);
                            spcVar.x.preRotate(spcVar.I);
                            Matrix matrix = spcVar.x;
                            if (spcVar.H) {
                                f4 = -1.0f;
                            } else {
                                f4 = 1.0f;
                            }
                            matrix.preScale(f4, 1.0f);
                            spcVar.x.preScale(f3, f2);
                            spcVar.x.preTranslate(-0.5f, -0.5f);
                            if (z) {
                                try {
                                    try {
                                        spcVar.s.a(videoFrame, spcVar.w, spcVar.x, spcVar.r.surfaceWidth(), spcVar.r.surfaceHeight(), z2, false);
                                        opc opcVar2 = spcVar.r;
                                        EGLSurface eGLSurface2 = opcVar2.e;
                                        if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (z3) {
                                            opcVar2.c(eGLSurface2);
                                            spcVar.s.a(videoFrame, spcVar.w, spcVar.x, spcVar.r.surfaceWidth(), spcVar.r.surfaceHeight(), z2, true);
                                            spcVar.r.e(true);
                                            spcVar.r.makeCurrent();
                                        }
                                        System.nanoTime();
                                        spcVar.r.e(false);
                                        if (!spcVar.a) {
                                            spcVar.a = true;
                                            ol.d3(new ncb((xsb) spcVar, (byte) 23));
                                        }
                                    } catch (GlUtil.GlOutOfMemoryException e) {
                                        Logging.e("VoIPEglRenderer", spcVar.b + "Error while drawing frame", e);
                                        spcVar.w.d();
                                        psc pscVar = spcVar.s;
                                        osc oscVar = pscVar.d;
                                        oscVar.a = null;
                                        int[] iArr = oscVar.b;
                                        if (iArr != null) {
                                            GLES20.glDeleteTextures(3, iArr, 0);
                                            oscVar.b = null;
                                        }
                                        pscVar.e = null;
                                        spcVar.J.release();
                                    }
                                } finally {
                                    videoFrame.release();
                                }
                            }
                            spcVar.d(z);
                            return;
                        }
                        spcVar.c("Dropping frame - No surface");
                        return;
                    }
                    return;
                }
            default:
                opc opcVar3 = spcVar.r;
                if (opcVar3 != null && opcVar3.hasSurface()) {
                    spcVar.c("clearSurface");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    spcVar.r.e(false);
                }
                opc opcVar4 = spcVar.r;
                if (opcVar4 != null && (eGLSurface = opcVar4.e) != EGL14.EGL_NO_SURFACE) {
                    opcVar4.c(eGLSurface);
                    spcVar.c("clearSurface in background");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    spcVar.r.e(true);
                    spcVar.r.makeCurrent();
                    return;
                }
                return;
        }
    }
}

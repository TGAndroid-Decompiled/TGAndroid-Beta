package defpackage;

import android.graphics.Matrix;
import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import org.webrtc.GlUtil;
import org.webrtc.Logging;
import org.webrtc.VideoFrame;
public final class osf implements Runnable {
    public final byte a;
    public final ssf b;

    public osf(ssf ssfVar, byte b) {
        this.a = b;
        this.b = ssfVar;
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
        ssf ssfVar = this.b;
        switch (b) {
            case 0:
                synchronized (ssfVar.y) {
                    VideoFrame videoFrame = ssfVar.H;
                    if (videoFrame != null) {
                        ssfVar.H = null;
                        nsf nsfVar = ssfVar.r;
                        if (nsfVar != null && nsfVar.hasSurface()) {
                            synchronized (ssfVar.f) {
                                long j = ssfVar.n;
                                if (j != Long.MAX_VALUE) {
                                    if (j > 0) {
                                        long nanoTime = System.nanoTime();
                                        long j2 = ssfVar.h;
                                        if (nanoTime >= j2) {
                                            long j3 = j2 + ssfVar.n;
                                            ssfVar.h = j3;
                                            ssfVar.h = Math.max(j3, nanoTime);
                                        }
                                    }
                                    z = true;
                                }
                                z = false;
                            }
                            System.nanoTime();
                            if (Math.abs(ssfVar.L) != 90 && Math.abs(ssfVar.L) != 270) {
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
                            synchronized (ssfVar.I) {
                                f = ssfVar.J;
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
                            ssfVar.x.reset();
                            ssfVar.x.preTranslate(0.5f, 0.5f);
                            ssfVar.x.preRotate(ssfVar.L);
                            Matrix matrix = ssfVar.x;
                            if (ssfVar.K) {
                                f4 = -1.0f;
                            } else {
                                f4 = 1.0f;
                            }
                            matrix.preScale(f4, 1.0f);
                            ssfVar.x.preScale(f3, f2);
                            ssfVar.x.preTranslate(-0.5f, -0.5f);
                            if (z) {
                                try {
                                    try {
                                        ssfVar.s.a(videoFrame, ssfVar.w, ssfVar.x, ssfVar.r.surfaceWidth(), ssfVar.r.surfaceHeight(), z2, false);
                                        nsf nsfVar2 = ssfVar.r;
                                        EGLSurface eGLSurface2 = nsfVar2.e;
                                        if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (z3) {
                                            nsfVar2.c(eGLSurface2);
                                            ssfVar.s.a(videoFrame, ssfVar.w, ssfVar.x, ssfVar.r.surfaceWidth(), ssfVar.r.surfaceHeight(), z2, true);
                                            ssfVar.r.e(true);
                                            ssfVar.r.makeCurrent();
                                        }
                                        System.nanoTime();
                                        ssfVar.r.e(false);
                                        if (!ssfVar.a) {
                                            ssfVar.a = true;
                                            pm.h3(new ocb((cue) ssfVar, (byte) 17));
                                        }
                                    } catch (GlUtil.GlOutOfMemoryException e) {
                                        Logging.e("VoIPEglRenderer", ssfVar.b + "Error while drawing frame", e);
                                        ssfVar.w.d();
                                        nvf nvfVar = ssfVar.s;
                                        mvf mvfVar = nvfVar.d;
                                        mvfVar.a = null;
                                        int[] iArr = mvfVar.b;
                                        if (iArr != null) {
                                            GLES20.glDeleteTextures(3, iArr, 0);
                                            mvfVar.b = null;
                                        }
                                        nvfVar.e = null;
                                        ssfVar.M.release();
                                    }
                                } finally {
                                    videoFrame.release();
                                }
                            }
                            ssfVar.d(z);
                            return;
                        }
                        ssfVar.c("Dropping frame - No surface");
                        return;
                    }
                    return;
                }
            default:
                nsf nsfVar3 = ssfVar.r;
                if (nsfVar3 != null && nsfVar3.hasSurface()) {
                    ssfVar.c("clearSurface");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    ssfVar.r.e(false);
                }
                nsf nsfVar4 = ssfVar.r;
                if (nsfVar4 != null && (eGLSurface = nsfVar4.e) != EGL14.EGL_NO_SURFACE) {
                    nsfVar4.c(eGLSurface);
                    ssfVar.c("clearSurface in background");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    ssfVar.r.e(true);
                    ssfVar.r.makeCurrent();
                    return;
                }
                return;
        }
    }
}

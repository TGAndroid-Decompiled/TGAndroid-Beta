package defpackage;

import android.graphics.Matrix;
import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import org.webrtc.GlUtil;
import org.webrtc.Logging;
import org.webrtc.VideoFrame;
public final class ptc implements Runnable {
    public final byte a;
    public final stc b;

    public ptc(stc stcVar, byte b) {
        this.a = b;
        this.b = stcVar;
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
        stc stcVar = this.b;
        switch (b) {
            case 0:
                synchronized (stcVar.y) {
                    VideoFrame videoFrame = stcVar.E;
                    if (videoFrame != null) {
                        stcVar.E = null;
                        ntc ntcVar = stcVar.r;
                        if (ntcVar != null && ntcVar.hasSurface()) {
                            synchronized (stcVar.f) {
                                long j = stcVar.n;
                                if (j != Long.MAX_VALUE) {
                                    if (j > 0) {
                                        long nanoTime = System.nanoTime();
                                        long j2 = stcVar.h;
                                        if (nanoTime >= j2) {
                                            long j3 = j2 + stcVar.n;
                                            stcVar.h = j3;
                                            stcVar.h = Math.max(j3, nanoTime);
                                        }
                                    }
                                    z = true;
                                }
                                z = false;
                            }
                            System.nanoTime();
                            if (Math.abs(stcVar.I) != 90 && Math.abs(stcVar.I) != 270) {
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
                            synchronized (stcVar.F) {
                                f = stcVar.G;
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
                            stcVar.x.reset();
                            stcVar.x.preTranslate(0.5f, 0.5f);
                            stcVar.x.preRotate(stcVar.I);
                            Matrix matrix = stcVar.x;
                            if (stcVar.H) {
                                f4 = -1.0f;
                            } else {
                                f4 = 1.0f;
                            }
                            matrix.preScale(f4, 1.0f);
                            stcVar.x.preScale(f3, f2);
                            stcVar.x.preTranslate(-0.5f, -0.5f);
                            if (z) {
                                try {
                                    try {
                                        stcVar.s.a(videoFrame, stcVar.w, stcVar.x, stcVar.r.surfaceWidth(), stcVar.r.surfaceHeight(), z2, false);
                                        ntc ntcVar2 = stcVar.r;
                                        EGLSurface eGLSurface2 = ntcVar2.e;
                                        if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (z3) {
                                            ntcVar2.c(eGLSurface2);
                                            stcVar.s.a(videoFrame, stcVar.w, stcVar.x, stcVar.r.surfaceWidth(), stcVar.r.surfaceHeight(), z2, true);
                                            stcVar.r.e(true);
                                            stcVar.r.makeCurrent();
                                        }
                                        System.nanoTime();
                                        stcVar.r.e(false);
                                        if (!stcVar.a) {
                                            stcVar.a = true;
                                            bm.f3(new vtb((xwb) stcVar, (byte) 6));
                                        }
                                    } catch (GlUtil.GlOutOfMemoryException e) {
                                        Logging.e("VoIPEglRenderer", stcVar.b + "Error while drawing frame", e);
                                        stcVar.w.d();
                                        owc owcVar = stcVar.s;
                                        nwc nwcVar = owcVar.d;
                                        nwcVar.a = null;
                                        int[] iArr = nwcVar.b;
                                        if (iArr != null) {
                                            GLES20.glDeleteTextures(3, iArr, 0);
                                            nwcVar.b = null;
                                        }
                                        owcVar.e = null;
                                        stcVar.J.release();
                                    }
                                } finally {
                                    videoFrame.release();
                                }
                            }
                            stcVar.d(z);
                            return;
                        }
                        stcVar.c("Dropping frame - No surface");
                        return;
                    }
                    return;
                }
            default:
                ntc ntcVar3 = stcVar.r;
                if (ntcVar3 != null && ntcVar3.hasSurface()) {
                    stcVar.c("clearSurface");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    stcVar.r.e(false);
                }
                ntc ntcVar4 = stcVar.r;
                if (ntcVar4 != null && (eGLSurface = ntcVar4.e) != EGL14.EGL_NO_SURFACE) {
                    ntcVar4.c(eGLSurface);
                    stcVar.c("clearSurface in background");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    stcVar.r.e(true);
                    stcVar.r.makeCurrent();
                    return;
                }
                return;
        }
    }
}

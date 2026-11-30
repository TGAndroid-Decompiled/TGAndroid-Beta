package defpackage;

import android.graphics.Matrix;
import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import org.webrtc.GlUtil;
import org.webrtc.Logging;
import org.webrtc.VideoFrame;
public final class onc implements Runnable {
    public final byte a;
    public final rnc b;

    public onc(rnc rncVar, byte b) {
        this.a = b;
        this.b = rncVar;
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
        rnc rncVar = this.b;
        switch (b) {
            case 0:
                synchronized (rncVar.y) {
                    VideoFrame videoFrame = rncVar.E;
                    if (videoFrame != null) {
                        rncVar.E = null;
                        mnc mncVar = rncVar.r;
                        if (mncVar != null && mncVar.hasSurface()) {
                            synchronized (rncVar.f) {
                                long j = rncVar.n;
                                if (j != Long.MAX_VALUE) {
                                    if (j > 0) {
                                        long nanoTime = System.nanoTime();
                                        long j2 = rncVar.h;
                                        if (nanoTime >= j2) {
                                            long j3 = j2 + rncVar.n;
                                            rncVar.h = j3;
                                            rncVar.h = Math.max(j3, nanoTime);
                                        }
                                    }
                                    z = true;
                                }
                                z = false;
                            }
                            System.nanoTime();
                            if (Math.abs(rncVar.I) != 90 && Math.abs(rncVar.I) != 270) {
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
                            synchronized (rncVar.F) {
                                f = rncVar.G;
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
                            rncVar.x.reset();
                            rncVar.x.preTranslate(0.5f, 0.5f);
                            rncVar.x.preRotate(rncVar.I);
                            Matrix matrix = rncVar.x;
                            if (rncVar.H) {
                                f4 = -1.0f;
                            } else {
                                f4 = 1.0f;
                            }
                            matrix.preScale(f4, 1.0f);
                            rncVar.x.preScale(f3, f2);
                            rncVar.x.preTranslate(-0.5f, -0.5f);
                            if (z) {
                                try {
                                    try {
                                        rncVar.s.a(videoFrame, rncVar.w, rncVar.x, rncVar.r.surfaceWidth(), rncVar.r.surfaceHeight(), z2, false);
                                        mnc mncVar2 = rncVar.r;
                                        EGLSurface eGLSurface2 = mncVar2.e;
                                        if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (z3) {
                                            mncVar2.c(eGLSurface2);
                                            rncVar.s.a(videoFrame, rncVar.w, rncVar.x, rncVar.r.surfaceWidth(), rncVar.r.surfaceHeight(), z2, true);
                                            rncVar.r.e(true);
                                            rncVar.r.makeCurrent();
                                        }
                                        System.nanoTime();
                                        rncVar.r.e(false);
                                        if (!rncVar.a) {
                                            rncVar.a = true;
                                            hl.d3(new qbb((yqb) rncVar, (byte) 21));
                                        }
                                    } catch (GlUtil.GlOutOfMemoryException e) {
                                        Logging.e("VoIPEglRenderer", rncVar.b + "Error while drawing frame", e);
                                        rncVar.w.d();
                                        qqc qqcVar = rncVar.s;
                                        pqc pqcVar = qqcVar.d;
                                        pqcVar.a = null;
                                        int[] iArr = pqcVar.b;
                                        if (iArr != null) {
                                            GLES20.glDeleteTextures(3, iArr, 0);
                                            pqcVar.b = null;
                                        }
                                        qqcVar.e = null;
                                        rncVar.J.release();
                                    }
                                } finally {
                                    videoFrame.release();
                                }
                            }
                            rncVar.d(z);
                            return;
                        }
                        rncVar.c("Dropping frame - No surface");
                        return;
                    }
                    return;
                }
            default:
                mnc mncVar3 = rncVar.r;
                if (mncVar3 != null && mncVar3.hasSurface()) {
                    rncVar.c("clearSurface");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    rncVar.r.e(false);
                }
                mnc mncVar4 = rncVar.r;
                if (mncVar4 != null && (eGLSurface = mncVar4.e) != EGL14.EGL_NO_SURFACE) {
                    mncVar4.c(eGLSurface);
                    rncVar.c("clearSurface in background");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    rncVar.r.e(true);
                    rncVar.r.makeCurrent();
                    return;
                }
                return;
        }
    }
}

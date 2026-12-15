package defpackage;

import android.graphics.Matrix;
import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import org.webrtc.GlUtil;
import org.webrtc.Logging;
import org.webrtc.VideoFrame;
public final class buc implements Runnable {
    public final byte a;
    public final euc b;

    public buc(euc eucVar, byte b) {
        this.a = b;
        this.b = eucVar;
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
        euc eucVar = this.b;
        switch (b) {
            case 0:
                synchronized (eucVar.y) {
                    VideoFrame videoFrame = eucVar.E;
                    if (videoFrame != null) {
                        eucVar.E = null;
                        ztc ztcVar = eucVar.r;
                        if (ztcVar != null && ztcVar.hasSurface()) {
                            synchronized (eucVar.f) {
                                long j = eucVar.n;
                                if (j != Long.MAX_VALUE) {
                                    if (j > 0) {
                                        long nanoTime = System.nanoTime();
                                        long j2 = eucVar.h;
                                        if (nanoTime >= j2) {
                                            long j3 = j2 + eucVar.n;
                                            eucVar.h = j3;
                                            eucVar.h = Math.max(j3, nanoTime);
                                        }
                                    }
                                    z = true;
                                }
                                z = false;
                            }
                            System.nanoTime();
                            if (Math.abs(eucVar.I) != 90 && Math.abs(eucVar.I) != 270) {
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
                            synchronized (eucVar.F) {
                                f = eucVar.G;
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
                            eucVar.x.reset();
                            eucVar.x.preTranslate(0.5f, 0.5f);
                            eucVar.x.preRotate(eucVar.I);
                            Matrix matrix = eucVar.x;
                            if (eucVar.H) {
                                f4 = -1.0f;
                            } else {
                                f4 = 1.0f;
                            }
                            matrix.preScale(f4, 1.0f);
                            eucVar.x.preScale(f3, f2);
                            eucVar.x.preTranslate(-0.5f, -0.5f);
                            if (z) {
                                try {
                                    try {
                                        eucVar.s.a(videoFrame, eucVar.w, eucVar.x, eucVar.r.surfaceWidth(), eucVar.r.surfaceHeight(), z2, false);
                                        ztc ztcVar2 = eucVar.r;
                                        EGLSurface eGLSurface2 = ztcVar2.e;
                                        if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (z3) {
                                            ztcVar2.c(eGLSurface2);
                                            eucVar.s.a(videoFrame, eucVar.w, eucVar.x, eucVar.r.surfaceWidth(), eucVar.r.surfaceHeight(), z2, true);
                                            eucVar.r.e(true);
                                            eucVar.r.makeCurrent();
                                        }
                                        System.nanoTime();
                                        eucVar.r.e(false);
                                        if (!eucVar.a) {
                                            eucVar.a = true;
                                            bm.f3(new wrb((ixb) eucVar, (byte) 7));
                                        }
                                    } catch (GlUtil.GlOutOfMemoryException e) {
                                        Logging.e("VoIPEglRenderer", eucVar.b + "Error while drawing frame", e);
                                        eucVar.w.d();
                                        bxc bxcVar = eucVar.s;
                                        axc axcVar = bxcVar.d;
                                        axcVar.a = null;
                                        int[] iArr = axcVar.b;
                                        if (iArr != null) {
                                            GLES20.glDeleteTextures(3, iArr, 0);
                                            axcVar.b = null;
                                        }
                                        bxcVar.e = null;
                                        eucVar.J.release();
                                    }
                                } finally {
                                    videoFrame.release();
                                }
                            }
                            eucVar.d(z);
                            return;
                        }
                        eucVar.c("Dropping frame - No surface");
                        return;
                    }
                    return;
                }
            default:
                ztc ztcVar3 = eucVar.r;
                if (ztcVar3 != null && ztcVar3.hasSurface()) {
                    eucVar.c("clearSurface");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    eucVar.r.e(false);
                }
                ztc ztcVar4 = eucVar.r;
                if (ztcVar4 != null && (eGLSurface = ztcVar4.e) != EGL14.EGL_NO_SURFACE) {
                    ztcVar4.c(eGLSurface);
                    eucVar.c("clearSurface in background");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    eucVar.r.e(true);
                    eucVar.r.makeCurrent();
                    return;
                }
                return;
        }
    }
}

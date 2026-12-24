package defpackage;

import android.graphics.Matrix;
import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import org.webrtc.GlUtil;
import org.webrtc.Logging;
import org.webrtc.VideoFrame;
public final class hxc implements Runnable {
    public final byte a;
    public final kxc b;

    public hxc(kxc kxcVar, byte b) {
        this.a = b;
        this.b = kxcVar;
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
        kxc kxcVar = this.b;
        switch (b) {
            case 0:
                synchronized (kxcVar.y) {
                    VideoFrame videoFrame = kxcVar.E;
                    if (videoFrame != null) {
                        kxcVar.E = null;
                        gxc gxcVar = kxcVar.r;
                        if (gxcVar != null && gxcVar.hasSurface()) {
                            synchronized (kxcVar.f) {
                                long j = kxcVar.n;
                                if (j != Long.MAX_VALUE) {
                                    if (j > 0) {
                                        long nanoTime = System.nanoTime();
                                        long j2 = kxcVar.h;
                                        if (nanoTime >= j2) {
                                            long j3 = j2 + kxcVar.n;
                                            kxcVar.h = j3;
                                            kxcVar.h = Math.max(j3, nanoTime);
                                        }
                                    }
                                    z = true;
                                }
                                z = false;
                            }
                            System.nanoTime();
                            if (Math.abs(kxcVar.I) != 90 && Math.abs(kxcVar.I) != 270) {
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
                            synchronized (kxcVar.F) {
                                f = kxcVar.G;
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
                            kxcVar.x.reset();
                            kxcVar.x.preTranslate(0.5f, 0.5f);
                            kxcVar.x.preRotate(kxcVar.I);
                            Matrix matrix = kxcVar.x;
                            if (kxcVar.H) {
                                f4 = -1.0f;
                            } else {
                                f4 = 1.0f;
                            }
                            matrix.preScale(f4, 1.0f);
                            kxcVar.x.preScale(f3, f2);
                            kxcVar.x.preTranslate(-0.5f, -0.5f);
                            if (z) {
                                try {
                                    try {
                                        kxcVar.s.a(videoFrame, kxcVar.w, kxcVar.x, kxcVar.r.surfaceWidth(), kxcVar.r.surfaceHeight(), z2, false);
                                        gxc gxcVar2 = kxcVar.r;
                                        EGLSurface eGLSurface2 = gxcVar2.e;
                                        if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (z3) {
                                            gxcVar2.c(eGLSurface2);
                                            kxcVar.s.a(videoFrame, kxcVar.w, kxcVar.x, kxcVar.r.surfaceWidth(), kxcVar.r.surfaceHeight(), z2, true);
                                            kxcVar.r.e(true);
                                            kxcVar.r.makeCurrent();
                                        }
                                        System.nanoTime();
                                        kxcVar.r.e(false);
                                        if (!kxcVar.a) {
                                            kxcVar.a = true;
                                            bm.g3(new eyb((pzb) kxcVar, (byte) 4));
                                        }
                                    } catch (GlUtil.GlOutOfMemoryException e) {
                                        Logging.e("VoIPEglRenderer", kxcVar.b + "Error while drawing frame", e);
                                        kxcVar.w.d();
                                        i0d i0dVar = kxcVar.s;
                                        h0d h0dVar = i0dVar.d;
                                        h0dVar.a = null;
                                        int[] iArr = h0dVar.b;
                                        if (iArr != null) {
                                            GLES20.glDeleteTextures(3, iArr, 0);
                                            h0dVar.b = null;
                                        }
                                        i0dVar.e = null;
                                        kxcVar.J.release();
                                    }
                                } finally {
                                    videoFrame.release();
                                }
                            }
                            kxcVar.d(z);
                            return;
                        }
                        kxcVar.c("Dropping frame - No surface");
                        return;
                    }
                    return;
                }
            default:
                gxc gxcVar3 = kxcVar.r;
                if (gxcVar3 != null && gxcVar3.hasSurface()) {
                    kxcVar.c("clearSurface");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    kxcVar.r.e(false);
                }
                gxc gxcVar4 = kxcVar.r;
                if (gxcVar4 != null && (eGLSurface = gxcVar4.e) != EGL14.EGL_NO_SURFACE) {
                    gxcVar4.c(eGLSurface);
                    kxcVar.c("clearSurface in background");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    kxcVar.r.e(true);
                    kxcVar.r.makeCurrent();
                    return;
                }
                return;
        }
    }
}

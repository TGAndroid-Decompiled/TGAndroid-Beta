package defpackage;

import android.graphics.Matrix;
import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import org.webrtc.GlUtil;
import org.webrtc.Logging;
import org.webrtc.VideoFrame;
public final class h5d implements Runnable {
    public final byte a;
    public final k5d b;

    public h5d(k5d k5dVar, byte b) {
        this.a = b;
        this.b = k5dVar;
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
        k5d k5dVar = this.b;
        switch (b) {
            case 0:
                synchronized (k5dVar.y) {
                    VideoFrame videoFrame = k5dVar.H;
                    if (videoFrame != null) {
                        k5dVar.H = null;
                        g5d g5dVar = k5dVar.r;
                        if (g5dVar != null && g5dVar.hasSurface()) {
                            synchronized (k5dVar.f) {
                                long j = k5dVar.n;
                                if (j != Long.MAX_VALUE) {
                                    if (j > 0) {
                                        long nanoTime = System.nanoTime();
                                        long j2 = k5dVar.h;
                                        if (nanoTime >= j2) {
                                            long j3 = j2 + k5dVar.n;
                                            k5dVar.h = j3;
                                            k5dVar.h = Math.max(j3, nanoTime);
                                        }
                                    }
                                    z = true;
                                }
                                z = false;
                            }
                            System.nanoTime();
                            if (Math.abs(k5dVar.L) != 90 && Math.abs(k5dVar.L) != 270) {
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
                            synchronized (k5dVar.I) {
                                f = k5dVar.J;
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
                            k5dVar.x.reset();
                            k5dVar.x.preTranslate(0.5f, 0.5f);
                            k5dVar.x.preRotate(k5dVar.L);
                            Matrix matrix = k5dVar.x;
                            if (k5dVar.K) {
                                f4 = -1.0f;
                            } else {
                                f4 = 1.0f;
                            }
                            matrix.preScale(f4, 1.0f);
                            k5dVar.x.preScale(f3, f2);
                            k5dVar.x.preTranslate(-0.5f, -0.5f);
                            if (z) {
                                try {
                                    try {
                                        k5dVar.s.a(videoFrame, k5dVar.w, k5dVar.x, k5dVar.r.surfaceWidth(), k5dVar.r.surfaceHeight(), z2, false);
                                        g5d g5dVar2 = k5dVar.r;
                                        EGLSurface eGLSurface2 = g5dVar2.e;
                                        if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (z3) {
                                            g5dVar2.c(eGLSurface2);
                                            k5dVar.s.a(videoFrame, k5dVar.w, k5dVar.x, k5dVar.r.surfaceWidth(), k5dVar.r.surfaceHeight(), z2, true);
                                            k5dVar.r.e(true);
                                            k5dVar.r.makeCurrent();
                                        }
                                        System.nanoTime();
                                        k5dVar.r.e(false);
                                        if (!k5dVar.a) {
                                            k5dVar.a = true;
                                            cn.g3(new tsb((f6c) k5dVar, (byte) 17));
                                        }
                                    } catch (GlUtil.GlOutOfMemoryException e) {
                                        Logging.e("VoIPEglRenderer", k5dVar.b + "Error while drawing frame", e);
                                        k5dVar.w.d();
                                        l8d l8dVar = k5dVar.s;
                                        k8d k8dVar = l8dVar.d;
                                        k8dVar.a = null;
                                        int[] iArr = k8dVar.b;
                                        if (iArr != null) {
                                            GLES20.glDeleteTextures(3, iArr, 0);
                                            k8dVar.b = null;
                                        }
                                        l8dVar.e = null;
                                        k5dVar.M.release();
                                    }
                                } finally {
                                    videoFrame.release();
                                }
                            }
                            k5dVar.d(z);
                            return;
                        }
                        k5dVar.c("Dropping frame - No surface");
                        return;
                    }
                    return;
                }
            default:
                g5d g5dVar3 = k5dVar.r;
                if (g5dVar3 != null && g5dVar3.hasSurface()) {
                    k5dVar.c("clearSurface");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    k5dVar.r.e(false);
                }
                g5d g5dVar4 = k5dVar.r;
                if (g5dVar4 != null && (eGLSurface = g5dVar4.e) != EGL14.EGL_NO_SURFACE) {
                    g5dVar4.c(eGLSurface);
                    k5dVar.c("clearSurface in background");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    k5dVar.r.e(true);
                    k5dVar.r.makeCurrent();
                    return;
                }
                return;
        }
    }
}

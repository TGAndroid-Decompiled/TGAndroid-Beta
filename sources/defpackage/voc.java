package defpackage;

import android.graphics.Matrix;
import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import org.webrtc.GlUtil;
import org.webrtc.Logging;
import org.webrtc.VideoFrame;
public final class voc implements Runnable {
    public final byte a;
    public final yoc b;

    public voc(yoc yocVar, byte b) {
        this.a = b;
        this.b = yocVar;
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
        yoc yocVar = this.b;
        switch (b) {
            case 0:
                synchronized (yocVar.y) {
                    VideoFrame videoFrame = yocVar.E;
                    if (videoFrame != null) {
                        yocVar.E = null;
                        uoc uocVar = yocVar.r;
                        if (uocVar != null && uocVar.hasSurface()) {
                            synchronized (yocVar.f) {
                                long j = yocVar.n;
                                if (j != Long.MAX_VALUE) {
                                    if (j > 0) {
                                        long nanoTime = System.nanoTime();
                                        long j2 = yocVar.h;
                                        if (nanoTime >= j2) {
                                            long j3 = j2 + yocVar.n;
                                            yocVar.h = j3;
                                            yocVar.h = Math.max(j3, nanoTime);
                                        }
                                    }
                                    z = true;
                                }
                                z = false;
                            }
                            System.nanoTime();
                            if (Math.abs(yocVar.I) != 90 && Math.abs(yocVar.I) != 270) {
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
                            synchronized (yocVar.F) {
                                f = yocVar.G;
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
                            yocVar.x.reset();
                            yocVar.x.preTranslate(0.5f, 0.5f);
                            yocVar.x.preRotate(yocVar.I);
                            Matrix matrix = yocVar.x;
                            if (yocVar.H) {
                                f4 = -1.0f;
                            } else {
                                f4 = 1.0f;
                            }
                            matrix.preScale(f4, 1.0f);
                            yocVar.x.preScale(f3, f2);
                            yocVar.x.preTranslate(-0.5f, -0.5f);
                            if (z) {
                                try {
                                    try {
                                        yocVar.s.a(videoFrame, yocVar.w, yocVar.x, yocVar.r.surfaceWidth(), yocVar.r.surfaceHeight(), z2, false);
                                        uoc uocVar2 = yocVar.r;
                                        EGLSurface eGLSurface2 = uocVar2.e;
                                        if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (z3) {
                                            uocVar2.c(eGLSurface2);
                                            yocVar.s.a(videoFrame, yocVar.w, yocVar.x, yocVar.r.surfaceWidth(), yocVar.r.surfaceHeight(), z2, true);
                                            yocVar.r.e(true);
                                            yocVar.r.makeCurrent();
                                        }
                                        System.nanoTime();
                                        yocVar.r.e(false);
                                        if (!yocVar.a) {
                                            yocVar.a = true;
                                            gl.d3(new pbb((fsb) yocVar, (byte) 25));
                                        }
                                    } catch (GlUtil.GlOutOfMemoryException e) {
                                        Logging.e("VoIPEglRenderer", yocVar.b + "Error while drawing frame", e);
                                        yocVar.w.d();
                                        vrc vrcVar = yocVar.s;
                                        urc urcVar = vrcVar.d;
                                        urcVar.a = null;
                                        int[] iArr = urcVar.b;
                                        if (iArr != null) {
                                            GLES20.glDeleteTextures(3, iArr, 0);
                                            urcVar.b = null;
                                        }
                                        vrcVar.e = null;
                                        yocVar.J.release();
                                    }
                                } finally {
                                    videoFrame.release();
                                }
                            }
                            yocVar.d(z);
                            return;
                        }
                        yocVar.c("Dropping frame - No surface");
                        return;
                    }
                    return;
                }
            default:
                uoc uocVar3 = yocVar.r;
                if (uocVar3 != null && uocVar3.hasSurface()) {
                    yocVar.c("clearSurface");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    yocVar.r.e(false);
                }
                uoc uocVar4 = yocVar.r;
                if (uocVar4 != null && (eGLSurface = uocVar4.e) != EGL14.EGL_NO_SURFACE) {
                    uocVar4.c(eGLSurface);
                    yocVar.c("clearSurface in background");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    yocVar.r.e(true);
                    yocVar.r.makeCurrent();
                    return;
                }
                return;
        }
    }
}

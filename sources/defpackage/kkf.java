package defpackage;

import android.graphics.Matrix;
import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import org.webrtc.GlUtil;
import org.webrtc.Logging;
import org.webrtc.VideoFrame;
public final class kkf implements Runnable {
    public final byte a;
    public final okf b;

    public kkf(okf okfVar, byte b) {
        this.a = b;
        this.b = okfVar;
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
        okf okfVar = this.b;
        switch (b) {
            case 0:
                synchronized (okfVar.y) {
                    VideoFrame videoFrame = okfVar.H;
                    if (videoFrame != null) {
                        okfVar.H = null;
                        jkf jkfVar = okfVar.r;
                        if (jkfVar != null && jkfVar.hasSurface()) {
                            synchronized (okfVar.f) {
                                long j = okfVar.n;
                                if (j != Long.MAX_VALUE) {
                                    if (j > 0) {
                                        long nanoTime = System.nanoTime();
                                        long j2 = okfVar.h;
                                        if (nanoTime >= j2) {
                                            long j3 = j2 + okfVar.n;
                                            okfVar.h = j3;
                                            okfVar.h = Math.max(j3, nanoTime);
                                        }
                                    }
                                    z = true;
                                }
                                z = false;
                            }
                            System.nanoTime();
                            if (Math.abs(okfVar.L) != 90 && Math.abs(okfVar.L) != 270) {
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
                            synchronized (okfVar.I) {
                                f = okfVar.J;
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
                            okfVar.x.reset();
                            okfVar.x.preTranslate(0.5f, 0.5f);
                            okfVar.x.preRotate(okfVar.L);
                            Matrix matrix = okfVar.x;
                            if (okfVar.K) {
                                f4 = -1.0f;
                            } else {
                                f4 = 1.0f;
                            }
                            matrix.preScale(f4, 1.0f);
                            okfVar.x.preScale(f3, f2);
                            okfVar.x.preTranslate(-0.5f, -0.5f);
                            if (z) {
                                try {
                                    try {
                                        okfVar.s.a(videoFrame, okfVar.w, okfVar.x, okfVar.r.surfaceWidth(), okfVar.r.surfaceHeight(), z2, false);
                                        jkf jkfVar2 = okfVar.r;
                                        EGLSurface eGLSurface2 = jkfVar2.e;
                                        if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (z3) {
                                            jkfVar2.c(eGLSurface2);
                                            okfVar.s.a(videoFrame, okfVar.w, okfVar.x, okfVar.r.surfaceWidth(), okfVar.r.surfaceHeight(), z2, true);
                                            okfVar.r.e(true);
                                            okfVar.r.makeCurrent();
                                        }
                                        System.nanoTime();
                                        okfVar.r.e(false);
                                        if (!okfVar.a) {
                                            okfVar.a = true;
                                            nm.h3(new vib((ale) okfVar, (byte) 20));
                                        }
                                    } catch (GlUtil.GlOutOfMemoryException e) {
                                        Logging.e("VoIPEglRenderer", okfVar.b + "Error while drawing frame", e);
                                        okfVar.w.d();
                                        knf knfVar = okfVar.s;
                                        jnf jnfVar = knfVar.d;
                                        jnfVar.a = null;
                                        int[] iArr = jnfVar.b;
                                        if (iArr != null) {
                                            GLES20.glDeleteTextures(3, iArr, 0);
                                            jnfVar.b = null;
                                        }
                                        knfVar.e = null;
                                        okfVar.M.release();
                                    }
                                } finally {
                                    videoFrame.release();
                                }
                            }
                            okfVar.d(z);
                            return;
                        }
                        okfVar.c("Dropping frame - No surface");
                        return;
                    }
                    return;
                }
            default:
                jkf jkfVar3 = okfVar.r;
                if (jkfVar3 != null && jkfVar3.hasSurface()) {
                    okfVar.c("clearSurface");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    okfVar.r.e(false);
                }
                jkf jkfVar4 = okfVar.r;
                if (jkfVar4 != null && (eGLSurface = jkfVar4.e) != EGL14.EGL_NO_SURFACE) {
                    jkfVar4.c(eGLSurface);
                    okfVar.c("clearSurface in background");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    okfVar.r.e(true);
                    okfVar.r.makeCurrent();
                    return;
                }
                return;
        }
    }
}

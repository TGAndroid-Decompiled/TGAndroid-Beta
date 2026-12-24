package defpackage;

import android.graphics.Matrix;
import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import org.webrtc.GlUtil;
import org.webrtc.Logging;
import org.webrtc.VideoFrame;
public final class s6d implements Runnable {
    public final byte a;
    public final v6d b;

    public s6d(v6d v6dVar, byte b) {
        this.a = b;
        this.b = v6dVar;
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
        v6d v6dVar = this.b;
        switch (b) {
            case 0:
                synchronized (v6dVar.y) {
                    VideoFrame videoFrame = v6dVar.H;
                    if (videoFrame != null) {
                        v6dVar.H = null;
                        r6d r6dVar = v6dVar.r;
                        if (r6dVar != null && r6dVar.hasSurface()) {
                            synchronized (v6dVar.f) {
                                long j = v6dVar.n;
                                if (j != Long.MAX_VALUE) {
                                    if (j > 0) {
                                        long nanoTime = System.nanoTime();
                                        long j2 = v6dVar.h;
                                        if (nanoTime >= j2) {
                                            long j3 = j2 + v6dVar.n;
                                            v6dVar.h = j3;
                                            v6dVar.h = Math.max(j3, nanoTime);
                                        }
                                    }
                                    z = true;
                                }
                                z = false;
                            }
                            System.nanoTime();
                            if (Math.abs(v6dVar.L) != 90 && Math.abs(v6dVar.L) != 270) {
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
                            synchronized (v6dVar.I) {
                                f = v6dVar.J;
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
                            v6dVar.x.reset();
                            v6dVar.x.preTranslate(0.5f, 0.5f);
                            v6dVar.x.preRotate(v6dVar.L);
                            Matrix matrix = v6dVar.x;
                            if (v6dVar.K) {
                                f4 = -1.0f;
                            } else {
                                f4 = 1.0f;
                            }
                            matrix.preScale(f4, 1.0f);
                            v6dVar.x.preScale(f3, f2);
                            v6dVar.x.preTranslate(-0.5f, -0.5f);
                            if (z) {
                                try {
                                    try {
                                        v6dVar.s.a(videoFrame, v6dVar.w, v6dVar.x, v6dVar.r.surfaceWidth(), v6dVar.r.surfaceHeight(), z2, false);
                                        r6d r6dVar2 = v6dVar.r;
                                        EGLSurface eGLSurface2 = r6dVar2.e;
                                        if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (z3) {
                                            r6dVar2.c(eGLSurface2);
                                            v6dVar.s.a(videoFrame, v6dVar.w, v6dVar.x, v6dVar.r.surfaceWidth(), v6dVar.r.surfaceHeight(), z2, true);
                                            v6dVar.r.e(true);
                                            v6dVar.r.makeCurrent();
                                        }
                                        System.nanoTime();
                                        v6dVar.r.e(false);
                                        if (!v6dVar.a) {
                                            v6dVar.a = true;
                                            cn.g3(new vub((m7c) v6dVar, (byte) 15));
                                        }
                                    } catch (GlUtil.GlOutOfMemoryException e) {
                                        Logging.e("VoIPEglRenderer", v6dVar.b + "Error while drawing frame", e);
                                        v6dVar.w.d();
                                        x9d x9dVar = v6dVar.s;
                                        w9d w9dVar = x9dVar.d;
                                        w9dVar.a = null;
                                        int[] iArr = w9dVar.b;
                                        if (iArr != null) {
                                            GLES20.glDeleteTextures(3, iArr, 0);
                                            w9dVar.b = null;
                                        }
                                        x9dVar.e = null;
                                        v6dVar.M.release();
                                    }
                                } finally {
                                    videoFrame.release();
                                }
                            }
                            v6dVar.d(z);
                            return;
                        }
                        v6dVar.c("Dropping frame - No surface");
                        return;
                    }
                    return;
                }
            default:
                r6d r6dVar3 = v6dVar.r;
                if (r6dVar3 != null && r6dVar3.hasSurface()) {
                    v6dVar.c("clearSurface");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    v6dVar.r.e(false);
                }
                r6d r6dVar4 = v6dVar.r;
                if (r6dVar4 != null && (eGLSurface = r6dVar4.e) != EGL14.EGL_NO_SURFACE) {
                    r6dVar4.c(eGLSurface);
                    v6dVar.c("clearSurface in background");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    v6dVar.r.e(true);
                    v6dVar.r.makeCurrent();
                    return;
                }
                return;
        }
    }
}

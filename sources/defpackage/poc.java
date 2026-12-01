package defpackage;

import android.graphics.Matrix;
import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import org.webrtc.GlUtil;
import org.webrtc.Logging;
import org.webrtc.VideoFrame;
public final class poc implements Runnable {
    public final byte a;
    public final soc b;

    public poc(soc socVar, byte b) {
        this.a = b;
        this.b = socVar;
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
        soc socVar = this.b;
        switch (b) {
            case 0:
                synchronized (socVar.y) {
                    VideoFrame videoFrame = socVar.E;
                    if (videoFrame != null) {
                        socVar.E = null;
                        noc nocVar = socVar.r;
                        if (nocVar != null && nocVar.hasSurface()) {
                            synchronized (socVar.f) {
                                long j = socVar.n;
                                if (j != Long.MAX_VALUE) {
                                    if (j > 0) {
                                        long nanoTime = System.nanoTime();
                                        long j2 = socVar.h;
                                        if (nanoTime >= j2) {
                                            long j3 = j2 + socVar.n;
                                            socVar.h = j3;
                                            socVar.h = Math.max(j3, nanoTime);
                                        }
                                    }
                                    z = true;
                                }
                                z = false;
                            }
                            System.nanoTime();
                            if (Math.abs(socVar.I) != 90 && Math.abs(socVar.I) != 270) {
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
                            synchronized (socVar.F) {
                                f = socVar.G;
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
                            socVar.x.reset();
                            socVar.x.preTranslate(0.5f, 0.5f);
                            socVar.x.preRotate(socVar.I);
                            Matrix matrix = socVar.x;
                            if (socVar.H) {
                                f4 = -1.0f;
                            } else {
                                f4 = 1.0f;
                            }
                            matrix.preScale(f4, 1.0f);
                            socVar.x.preScale(f3, f2);
                            socVar.x.preTranslate(-0.5f, -0.5f);
                            if (z) {
                                try {
                                    try {
                                        socVar.s.a(videoFrame, socVar.w, socVar.x, socVar.r.surfaceWidth(), socVar.r.surfaceHeight(), z2, false);
                                        noc nocVar2 = socVar.r;
                                        EGLSurface eGLSurface2 = nocVar2.e;
                                        if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (z3) {
                                            nocVar2.c(eGLSurface2);
                                            socVar.s.a(videoFrame, socVar.w, socVar.x, socVar.r.surfaceWidth(), socVar.r.surfaceHeight(), z2, true);
                                            socVar.r.e(true);
                                            socVar.r.makeCurrent();
                                        }
                                        System.nanoTime();
                                        socVar.r.e(false);
                                        if (!socVar.a) {
                                            socVar.a = true;
                                            gl.d3(new lbb((asb) socVar, (byte) 25));
                                        }
                                    } catch (GlUtil.GlOutOfMemoryException e) {
                                        Logging.e("VoIPEglRenderer", socVar.b + "Error while drawing frame", e);
                                        socVar.w.d();
                                        qrc qrcVar = socVar.s;
                                        prc prcVar = qrcVar.d;
                                        prcVar.a = null;
                                        int[] iArr = prcVar.b;
                                        if (iArr != null) {
                                            GLES20.glDeleteTextures(3, iArr, 0);
                                            prcVar.b = null;
                                        }
                                        qrcVar.e = null;
                                        socVar.J.release();
                                    }
                                } finally {
                                    videoFrame.release();
                                }
                            }
                            socVar.d(z);
                            return;
                        }
                        socVar.c("Dropping frame - No surface");
                        return;
                    }
                    return;
                }
            default:
                noc nocVar3 = socVar.r;
                if (nocVar3 != null && nocVar3.hasSurface()) {
                    socVar.c("clearSurface");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    socVar.r.e(false);
                }
                noc nocVar4 = socVar.r;
                if (nocVar4 != null && (eGLSurface = nocVar4.e) != EGL14.EGL_NO_SURFACE) {
                    nocVar4.c(eGLSurface);
                    socVar.c("clearSurface in background");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    socVar.r.e(true);
                    socVar.r.makeCurrent();
                    return;
                }
                return;
        }
    }
}

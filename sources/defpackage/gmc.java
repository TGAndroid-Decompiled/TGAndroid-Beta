package defpackage;

import android.graphics.Matrix;
import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import org.webrtc.GlUtil;
import org.webrtc.Logging;
import org.webrtc.VideoFrame;
public final class gmc implements Runnable {
    public final byte a;
    public final jmc b;

    public gmc(jmc jmcVar, byte b) {
        this.a = b;
        this.b = jmcVar;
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
        jmc jmcVar = this.b;
        switch (b) {
            case 0:
                synchronized (jmcVar.y) {
                    VideoFrame videoFrame = jmcVar.E;
                    if (videoFrame != null) {
                        jmcVar.E = null;
                        emc emcVar = jmcVar.r;
                        if (emcVar != null && emcVar.hasSurface()) {
                            synchronized (jmcVar.f) {
                                long j = jmcVar.n;
                                if (j != Long.MAX_VALUE) {
                                    if (j > 0) {
                                        long nanoTime = System.nanoTime();
                                        long j2 = jmcVar.h;
                                        if (nanoTime >= j2) {
                                            long j3 = j2 + jmcVar.n;
                                            jmcVar.h = j3;
                                            jmcVar.h = Math.max(j3, nanoTime);
                                        }
                                    }
                                    z = true;
                                }
                                z = false;
                            }
                            System.nanoTime();
                            if (Math.abs(jmcVar.I) != 90 && Math.abs(jmcVar.I) != 270) {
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
                            synchronized (jmcVar.F) {
                                f = jmcVar.G;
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
                            jmcVar.x.reset();
                            jmcVar.x.preTranslate(0.5f, 0.5f);
                            jmcVar.x.preRotate(jmcVar.I);
                            Matrix matrix = jmcVar.x;
                            if (jmcVar.H) {
                                f4 = -1.0f;
                            } else {
                                f4 = 1.0f;
                            }
                            matrix.preScale(f4, 1.0f);
                            jmcVar.x.preScale(f3, f2);
                            jmcVar.x.preTranslate(-0.5f, -0.5f);
                            if (z) {
                                try {
                                    try {
                                        jmcVar.s.a(videoFrame, jmcVar.w, jmcVar.x, jmcVar.r.surfaceWidth(), jmcVar.r.surfaceHeight(), z2, false);
                                        emc emcVar2 = jmcVar.r;
                                        EGLSurface eGLSurface2 = emcVar2.e;
                                        if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (z3) {
                                            emcVar2.c(eGLSurface2);
                                            jmcVar.s.a(videoFrame, jmcVar.w, jmcVar.x, jmcVar.r.surfaceWidth(), jmcVar.r.surfaceHeight(), z2, true);
                                            jmcVar.r.e(true);
                                            jmcVar.r.makeCurrent();
                                        }
                                        System.nanoTime();
                                        jmcVar.r.e(false);
                                        if (!jmcVar.a) {
                                            jmcVar.a = true;
                                            gl.d3(new ibb((qpb) jmcVar, (byte) 20));
                                        }
                                    } catch (GlUtil.GlOutOfMemoryException e) {
                                        Logging.e("VoIPEglRenderer", jmcVar.b + "Error while drawing frame", e);
                                        jmcVar.w.d();
                                        gpc gpcVar = jmcVar.s;
                                        fpc fpcVar = gpcVar.d;
                                        fpcVar.a = null;
                                        int[] iArr = fpcVar.b;
                                        if (iArr != null) {
                                            GLES20.glDeleteTextures(3, iArr, 0);
                                            fpcVar.b = null;
                                        }
                                        gpcVar.e = null;
                                        jmcVar.J.release();
                                    }
                                } finally {
                                    videoFrame.release();
                                }
                            }
                            jmcVar.d(z);
                            return;
                        }
                        jmcVar.c("Dropping frame - No surface");
                        return;
                    }
                    return;
                }
            default:
                emc emcVar3 = jmcVar.r;
                if (emcVar3 != null && emcVar3.hasSurface()) {
                    jmcVar.c("clearSurface");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    jmcVar.r.e(false);
                }
                emc emcVar4 = jmcVar.r;
                if (emcVar4 != null && (eGLSurface = emcVar4.e) != EGL14.EGL_NO_SURFACE) {
                    emcVar4.c(eGLSurface);
                    jmcVar.c("clearSurface in background");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    jmcVar.r.e(true);
                    jmcVar.r.makeCurrent();
                    return;
                }
                return;
        }
    }
}

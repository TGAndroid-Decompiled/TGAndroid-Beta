package defpackage;

import android.graphics.Matrix;
import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import org.webrtc.GlUtil;
import org.webrtc.Logging;
import org.webrtc.VideoFrame;
public final class fsc implements Runnable {
    public final byte a;
    public final isc b;

    public fsc(isc iscVar, byte b) {
        this.a = b;
        this.b = iscVar;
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
        isc iscVar = this.b;
        switch (b) {
            case 0:
                synchronized (iscVar.y) {
                    VideoFrame videoFrame = iscVar.E;
                    if (videoFrame != null) {
                        iscVar.E = null;
                        esc escVar = iscVar.r;
                        if (escVar != null && escVar.hasSurface()) {
                            synchronized (iscVar.f) {
                                long j = iscVar.n;
                                if (j != Long.MAX_VALUE) {
                                    if (j > 0) {
                                        long nanoTime = System.nanoTime();
                                        long j2 = iscVar.h;
                                        if (nanoTime >= j2) {
                                            long j3 = j2 + iscVar.n;
                                            iscVar.h = j3;
                                            iscVar.h = Math.max(j3, nanoTime);
                                        }
                                    }
                                    z = true;
                                }
                                z = false;
                            }
                            System.nanoTime();
                            if (Math.abs(iscVar.I) != 90 && Math.abs(iscVar.I) != 270) {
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
                            synchronized (iscVar.F) {
                                f = iscVar.G;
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
                            iscVar.x.reset();
                            iscVar.x.preTranslate(0.5f, 0.5f);
                            iscVar.x.preRotate(iscVar.I);
                            Matrix matrix = iscVar.x;
                            if (iscVar.H) {
                                f4 = -1.0f;
                            } else {
                                f4 = 1.0f;
                            }
                            matrix.preScale(f4, 1.0f);
                            iscVar.x.preScale(f3, f2);
                            iscVar.x.preTranslate(-0.5f, -0.5f);
                            if (z) {
                                try {
                                    try {
                                        iscVar.s.a(videoFrame, iscVar.w, iscVar.x, iscVar.r.surfaceWidth(), iscVar.r.surfaceHeight(), z2, false);
                                        esc escVar2 = iscVar.r;
                                        EGLSurface eGLSurface2 = escVar2.e;
                                        if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (z3) {
                                            escVar2.c(eGLSurface2);
                                            iscVar.s.a(videoFrame, iscVar.w, iscVar.x, iscVar.r.surfaceWidth(), iscVar.r.surfaceHeight(), z2, true);
                                            iscVar.r.e(true);
                                            iscVar.r.makeCurrent();
                                        }
                                        System.nanoTime();
                                        iscVar.r.e(false);
                                        if (!iscVar.a) {
                                            iscVar.a = true;
                                            bm.f3(new psb((ovb) iscVar, (byte) 5));
                                        }
                                    } catch (GlUtil.GlOutOfMemoryException e) {
                                        Logging.e("VoIPEglRenderer", iscVar.b + "Error while drawing frame", e);
                                        iscVar.w.d();
                                        evc evcVar = iscVar.s;
                                        dvc dvcVar = evcVar.d;
                                        dvcVar.a = null;
                                        int[] iArr = dvcVar.b;
                                        if (iArr != null) {
                                            GLES20.glDeleteTextures(3, iArr, 0);
                                            dvcVar.b = null;
                                        }
                                        evcVar.e = null;
                                        iscVar.J.release();
                                    }
                                } finally {
                                    videoFrame.release();
                                }
                            }
                            iscVar.d(z);
                            return;
                        }
                        iscVar.c("Dropping frame - No surface");
                        return;
                    }
                    return;
                }
            default:
                esc escVar3 = iscVar.r;
                if (escVar3 != null && escVar3.hasSurface()) {
                    iscVar.c("clearSurface");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    iscVar.r.e(false);
                }
                esc escVar4 = iscVar.r;
                if (escVar4 != null && (eGLSurface = escVar4.e) != EGL14.EGL_NO_SURFACE) {
                    escVar4.c(eGLSurface);
                    iscVar.c("clearSurface in background");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    iscVar.r.e(true);
                    iscVar.r.makeCurrent();
                    return;
                }
                return;
        }
    }
}

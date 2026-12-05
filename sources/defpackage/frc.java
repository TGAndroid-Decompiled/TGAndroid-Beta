package defpackage;

import android.graphics.Matrix;
import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import org.webrtc.GlUtil;
import org.webrtc.Logging;
import org.webrtc.VideoFrame;
public final class frc implements Runnable {
    public final byte a;
    public final irc b;

    public frc(irc ircVar, byte b) {
        this.a = b;
        this.b = ircVar;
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
        irc ircVar = this.b;
        switch (b) {
            case 0:
                synchronized (ircVar.y) {
                    VideoFrame videoFrame = ircVar.E;
                    if (videoFrame != null) {
                        ircVar.E = null;
                        erc ercVar = ircVar.r;
                        if (ercVar != null && ercVar.hasSurface()) {
                            synchronized (ircVar.f) {
                                long j = ircVar.n;
                                if (j != Long.MAX_VALUE) {
                                    if (j > 0) {
                                        long nanoTime = System.nanoTime();
                                        long j2 = ircVar.h;
                                        if (nanoTime >= j2) {
                                            long j3 = j2 + ircVar.n;
                                            ircVar.h = j3;
                                            ircVar.h = Math.max(j3, nanoTime);
                                        }
                                    }
                                    z = true;
                                }
                                z = false;
                            }
                            System.nanoTime();
                            if (Math.abs(ircVar.I) != 90 && Math.abs(ircVar.I) != 270) {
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
                            synchronized (ircVar.F) {
                                f = ircVar.G;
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
                            ircVar.x.reset();
                            ircVar.x.preTranslate(0.5f, 0.5f);
                            ircVar.x.preRotate(ircVar.I);
                            Matrix matrix = ircVar.x;
                            if (ircVar.H) {
                                f4 = -1.0f;
                            } else {
                                f4 = 1.0f;
                            }
                            matrix.preScale(f4, 1.0f);
                            ircVar.x.preScale(f3, f2);
                            ircVar.x.preTranslate(-0.5f, -0.5f);
                            if (z) {
                                try {
                                    try {
                                        ircVar.s.a(videoFrame, ircVar.w, ircVar.x, ircVar.r.surfaceWidth(), ircVar.r.surfaceHeight(), z2, false);
                                        erc ercVar2 = ircVar.r;
                                        EGLSurface eGLSurface2 = ercVar2.e;
                                        if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (z3) {
                                            ercVar2.c(eGLSurface2);
                                            ircVar.s.a(videoFrame, ircVar.w, ircVar.x, ircVar.r.surfaceWidth(), ircVar.r.surfaceHeight(), z2, true);
                                            ircVar.r.e(true);
                                            ircVar.r.makeCurrent();
                                        }
                                        System.nanoTime();
                                        ircVar.r.e(false);
                                        if (!ircVar.a) {
                                            ircVar.a = true;
                                            pl.e3(new icb((lub) ircVar, (byte) 29));
                                        }
                                    } catch (GlUtil.GlOutOfMemoryException e) {
                                        Logging.e("VoIPEglRenderer", ircVar.b + "Error while drawing frame", e);
                                        ircVar.w.d();
                                        fuc fucVar = ircVar.s;
                                        euc eucVar = fucVar.d;
                                        eucVar.a = null;
                                        int[] iArr = eucVar.b;
                                        if (iArr != null) {
                                            GLES20.glDeleteTextures(3, iArr, 0);
                                            eucVar.b = null;
                                        }
                                        fucVar.e = null;
                                        ircVar.J.release();
                                    }
                                } finally {
                                    videoFrame.release();
                                }
                            }
                            ircVar.d(z);
                            return;
                        }
                        ircVar.c("Dropping frame - No surface");
                        return;
                    }
                    return;
                }
            default:
                erc ercVar3 = ircVar.r;
                if (ercVar3 != null && ercVar3.hasSurface()) {
                    ircVar.c("clearSurface");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    ircVar.r.e(false);
                }
                erc ercVar4 = ircVar.r;
                if (ercVar4 != null && (eGLSurface = ercVar4.e) != EGL14.EGL_NO_SURFACE) {
                    ercVar4.c(eGLSurface);
                    ircVar.c("clearSurface in background");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    ircVar.r.e(true);
                    ircVar.r.makeCurrent();
                    return;
                }
                return;
        }
    }
}

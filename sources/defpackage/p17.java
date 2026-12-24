package defpackage;

import android.graphics.SurfaceTexture;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;
public final class p17 implements k2d {
    public final byte a;
    public final int b;
    public final fi7 c;
    public final MediaController d;

    public p17(MediaController mediaController, int i, fi7 fi7Var, byte b) {
        this.a = b;
        this.d = mediaController;
        this.b = i;
        this.c = fi7Var;
    }

    @Override
    public final void onError(m2d m2dVar, Exception exc) {
        switch (this.a) {
            case 0:
                tk4.g(exc, true);
                return;
            default:
                return;
        }
    }

    @Override
    public final void onRenderedFirstFrame() {
        switch (this.a) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                MediaController mediaController = this.d;
                mediaController.E();
                iz izVar = mediaController.P0;
                if (izVar != null && !izVar.d) {
                    mediaController.Q0 = true;
                    izVar.setDrawingReady(true);
                    mediaController.R0.setTag(1);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void onSeekFinished(pl plVar) {
        byte b = this.a;
    }

    @Override
    public final void onSeekStarted(pl plVar) {
        byte b = this.a;
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        byte b = this.a;
        int i2 = this.b;
        switch (b) {
            case 0:
                MediaController mediaController = this.d;
                if (i2 == mediaController.q0) {
                    mediaController.F0(this.c, null, true, z, i);
                    return;
                }
                return;
            default:
                MediaController mediaController2 = this.d;
                ArrayList arrayList = mediaController2.V0;
                if (i2 == mediaController2.q0) {
                    fi7 fi7Var = this.c;
                    if (i != 4 && ((i != 1 && i != 2) || !z || fi7Var.b0 < 0.999f)) {
                        m2d m2dVar = mediaController2.m0;
                        if (m2dVar != null && mediaController2.x0 != 0.0f && (i == 3 || i == 1)) {
                            mediaController2.m0.p0((int) (((float) m2dVar.U()) * mediaController2.x0), false);
                            mediaController2.x0 = 0.0f;
                        }
                    } else {
                        fi7Var.b0 = 1.0f;
                        j38.f(fi7Var.K1).k(151, Integer.valueOf(fi7Var.i1()), 0);
                        if (!mediaController2.Y()) {
                            if (!arrayList.isEmpty() && (arrayList.size() > 1 || !fi7.d5(fi7Var.k))) {
                                mediaController2.S(true);
                            } else {
                                mediaController2.l(true, mediaController2.C(), fi7.d5(fi7Var.k), false);
                            }
                        }
                    }
                    if (mediaController2.m0 != null && hq.w()) {
                        mediaController2.m0.s0(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        switch (this.a) {
            case 0:
                if (this.d.I0 == null || !PhotoViewer.D0() || PhotoViewer.r0().V2 == null) {
                    return false;
                }
                PhotoViewer.r0().W2 = surfaceTexture;
                return true;
            default:
                return false;
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        byte b = this.a;
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        float f2;
        switch (this.a) {
            case 0:
                if (i2 == 0) {
                    f2 = 1.0f;
                } else {
                    f2 = (i * f) / i2;
                }
                MediaController mediaController = this.d;
                mediaController.S0 = f2;
                iz izVar = mediaController.P0;
                if (izVar != null) {
                    izVar.a(f2, 0);
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void c() {
    }

    private final void b(pl plVar) {
    }

    private final void d(pl plVar) {
    }

    private final void e(pl plVar) {
    }

    private final void f(pl plVar) {
    }

    private final void g(pl plVar) {
    }

    private final void h(pl plVar) {
    }

    private final void i(SurfaceTexture surfaceTexture) {
    }

    private final void j(SurfaceTexture surfaceTexture) {
    }

    private final void a(m2d m2dVar, Exception exc) {
    }

    @Override
    public final void onRenderedFirstFrame(pl plVar) {
        byte b = this.a;
    }

    private final void k(int i, int i2, float f, int i3) {
    }
}

package defpackage;

import android.graphics.SurfaceTexture;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;
public final class gu6 implements rpc {
    public final byte a;
    public final int b;
    public final ab7 c;
    public final MediaController d;

    public gu6(MediaController mediaController, int i, ab7 ab7Var, byte b) {
        this.a = b;
        this.d = mediaController;
        this.b = i;
        this.c = ab7Var;
    }

    @Override
    public final void onError(tpc tpcVar, Exception exc) {
        switch (this.a) {
            case 0:
                bg4.g(exc, true);
                return;
            default:
                return;
        }
    }

    @Override
    public final void onRenderedFirstFrame() {
        switch (this.a) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.K1;
                MediaController mediaController = this.d;
                mediaController.E();
                gy gyVar = mediaController.M0;
                if (gyVar != null && !gyVar.d) {
                    mediaController.N0 = true;
                    gyVar.setDrawingReady(true);
                    mediaController.O0.setTag(1);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void onSeekFinished(ok okVar) {
        byte b = this.a;
    }

    @Override
    public final void onSeekStarted(ok okVar) {
        byte b = this.a;
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        byte b = this.a;
        int i2 = this.b;
        switch (b) {
            case 0:
                MediaController mediaController = this.d;
                if (i2 == mediaController.n0) {
                    mediaController.F0(this.c, null, true, z, i);
                    return;
                }
                return;
            default:
                MediaController mediaController2 = this.d;
                ArrayList arrayList = mediaController2.S0;
                if (i2 == mediaController2.n0) {
                    ab7 ab7Var = this.c;
                    if (i != 4 && ((i != 1 && i != 2) || !z || ab7Var.b0 < 0.999f)) {
                        tpc tpcVar = mediaController2.j0;
                        if (tpcVar != null && mediaController2.u0 != 0.0f && (i == 3 || i == 1)) {
                            mediaController2.j0.p0((int) (((float) tpcVar.U()) * mediaController2.u0), false);
                            mediaController2.u0 = 0.0f;
                        }
                    } else {
                        ab7Var.b0 = 1.0f;
                        rv7.f(ab7Var.K1).k(151, Integer.valueOf(ab7Var.f1()), 0);
                        if (!mediaController2.Y()) {
                            if (!arrayList.isEmpty() && (arrayList.size() > 1 || !ab7.T4(ab7Var.k))) {
                                mediaController2.S(true);
                            } else {
                                mediaController2.l(true, mediaController2.C(), ab7.T4(ab7Var.k), false);
                            }
                        }
                    }
                    if (mediaController2.j0 != null && gp.w()) {
                        mediaController2.j0.s0(true);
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
                if (this.d.F0 == null || !PhotoViewer.C0() || PhotoViewer.r0().S2 == null) {
                    return false;
                }
                PhotoViewer.r0().T2 = surfaceTexture;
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
                mediaController.P0 = f2;
                gy gyVar = mediaController.M0;
                if (gyVar != null) {
                    gyVar.a(f2, 0);
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void c() {
    }

    private final void b(ok okVar) {
    }

    private final void d(ok okVar) {
    }

    private final void e(ok okVar) {
    }

    private final void f(ok okVar) {
    }

    private final void g(ok okVar) {
    }

    private final void h(ok okVar) {
    }

    private final void i(SurfaceTexture surfaceTexture) {
    }

    private final void j(SurfaceTexture surfaceTexture) {
    }

    private final void a(tpc tpcVar, Exception exc) {
    }

    @Override
    public final void onRenderedFirstFrame(ok okVar) {
        byte b = this.a;
    }

    private final void k(int i, int i2, float f, int i3) {
    }
}

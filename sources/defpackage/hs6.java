package defpackage;

import android.graphics.SurfaceTexture;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;
public final class hs6 implements gnc {
    public final byte a;
    public final int b;
    public final k97 c;
    public final MediaController d;

    public hs6(MediaController mediaController, int i, k97 k97Var, byte b) {
        this.a = b;
        this.d = mediaController;
        this.b = i;
        this.c = k97Var;
    }

    @Override
    public final void onError(inc incVar, Exception exc) {
        switch (this.a) {
            case 0:
                return;
            default:
                if4.g(exc, true);
                return;
        }
    }

    @Override
    public final void onRenderedFirstFrame() {
        switch (this.a) {
            case 0:
                return;
            default:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                MediaController mediaController = this.d;
                mediaController.E();
                ay ayVar = mediaController.M0;
                if (ayVar != null && !ayVar.d) {
                    mediaController.N0 = true;
                    ayVar.setDrawingReady(true);
                    mediaController.O0.setTag(1);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onSeekFinished(ik ikVar) {
        byte b = this.a;
    }

    @Override
    public final void onSeekStarted(ik ikVar) {
        byte b = this.a;
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        byte b = this.a;
        int i2 = this.b;
        switch (b) {
            case 0:
                MediaController mediaController = this.d;
                ArrayList arrayList = mediaController.S0;
                if (i2 == mediaController.n0) {
                    k97 k97Var = this.c;
                    if (i != 4 && ((i != 1 && i != 2) || !z || k97Var.b0 < 0.999f)) {
                        inc incVar = mediaController.j0;
                        if (incVar != null && mediaController.u0 != 0.0f && (i == 3 || i == 1)) {
                            mediaController.j0.p0((int) (((float) incVar.U()) * mediaController.u0), false);
                            mediaController.u0 = 0.0f;
                        }
                    } else {
                        k97Var.b0 = 1.0f;
                        yt7.f(k97Var.K1).k(151, Integer.valueOf(k97Var.f1()), 0);
                        if (!mediaController.d0()) {
                            if (!arrayList.isEmpty() && (arrayList.size() > 1 || !k97.R4(k97Var.k))) {
                                mediaController.X(true);
                            } else {
                                mediaController.m(true, mediaController.D(), k97.R4(k97Var.k), false);
                            }
                        }
                    }
                    if (mediaController.j0 != null && yo.w()) {
                        mediaController.j0.s0(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                MediaController mediaController2 = this.d;
                if (i2 == mediaController2.n0) {
                    mediaController2.L0(this.c, null, true, z, i);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        switch (this.a) {
            case 0:
                return false;
            default:
                if (this.d.F0 == null || !PhotoViewer.C0() || PhotoViewer.r0().S2 == null) {
                    return false;
                }
                PhotoViewer.r0().T2 = surfaceTexture;
                return true;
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
                return;
            default:
                if (i2 == 0) {
                    f2 = 1.0f;
                } else {
                    f2 = (i * f) / i2;
                }
                MediaController mediaController = this.d;
                mediaController.P0 = f2;
                ay ayVar = mediaController.M0;
                if (ayVar != null) {
                    ayVar.a(f2, 0);
                    return;
                }
                return;
        }
    }

    private final void b() {
    }

    private final void c(ik ikVar) {
    }

    private final void d(ik ikVar) {
    }

    private final void e(ik ikVar) {
    }

    private final void f(ik ikVar) {
    }

    private final void g(ik ikVar) {
    }

    private final void h(ik ikVar) {
    }

    private final void i(SurfaceTexture surfaceTexture) {
    }

    private final void j(SurfaceTexture surfaceTexture) {
    }

    @Override
    public final void onRenderedFirstFrame(ik ikVar) {
        byte b = this.a;
    }

    private final void a(inc incVar, Exception exc) {
    }

    private final void k(int i, int i2, float f, int i3) {
    }
}

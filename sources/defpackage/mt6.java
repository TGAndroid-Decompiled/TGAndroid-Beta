package defpackage;

import android.graphics.SurfaceTexture;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;
public final class mt6 implements boc {
    public final byte a;
    public final int b;
    public final pa7 c;
    public final MediaController d;

    public mt6(MediaController mediaController, int i, pa7 pa7Var, byte b) {
        this.a = b;
        this.d = mediaController;
        this.b = i;
        this.c = pa7Var;
    }

    @Override
    public final void onError(doc docVar, Exception exc) {
        switch (this.a) {
            case 0:
                return;
            default:
                mf4.g(exc, true);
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
                gy gyVar = mediaController.M0;
                if (gyVar != null && !gyVar.d) {
                    mediaController.N0 = true;
                    gyVar.setDrawingReady(true);
                    mediaController.O0.setTag(1);
                    return;
                }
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
                ArrayList arrayList = mediaController.S0;
                if (i2 == mediaController.n0) {
                    pa7 pa7Var = this.c;
                    if (i != 4 && ((i != 1 && i != 2) || !z || pa7Var.b0 < 0.999f)) {
                        doc docVar = mediaController.j0;
                        if (docVar != null && mediaController.u0 != 0.0f && (i == 3 || i == 1)) {
                            mediaController.j0.p0((int) (((float) docVar.U()) * mediaController.u0), false);
                            mediaController.u0 = 0.0f;
                        }
                    } else {
                        pa7Var.b0 = 1.0f;
                        dv7.f(pa7Var.K1).k(151, Integer.valueOf(pa7Var.f1()), 0);
                        if (!mediaController.d0()) {
                            if (!arrayList.isEmpty() && (arrayList.size() > 1 || !pa7.R4(pa7Var.k))) {
                                mediaController.X(true);
                            } else {
                                mediaController.m(true, mediaController.D(), pa7.R4(pa7Var.k), false);
                            }
                        }
                    }
                    if (mediaController.j0 != null && fp.w()) {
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
                gy gyVar = mediaController.M0;
                if (gyVar != null) {
                    gyVar.a(f2, 0);
                    return;
                }
                return;
        }
    }

    private final void b() {
    }

    private final void c(ok okVar) {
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

    @Override
    public final void onRenderedFirstFrame(ok okVar) {
        byte b = this.a;
    }

    private final void a(doc docVar, Exception exc) {
    }

    private final void k(int i, int i2, float f, int i3) {
    }
}

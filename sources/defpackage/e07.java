package defpackage;

import android.graphics.SurfaceTexture;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;
public final class e07 implements zzc {
    public final byte a;
    public final int b;
    public final ug7 c;
    public final MediaController d;

    public e07(MediaController mediaController, int i, ug7 ug7Var, byte b) {
        this.a = b;
        this.d = mediaController;
        this.b = i;
        this.c = ug7Var;
    }

    @Override
    public final void onError(b0d b0dVar, Exception exc) {
        switch (this.a) {
            case 0:
                pj4.g(exc, true);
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
                iy iyVar = mediaController.P0;
                if (iyVar != null && !iyVar.d) {
                    mediaController.Q0 = true;
                    iyVar.setDrawingReady(true);
                    mediaController.R0.setTag(1);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void onSeekFinished(pk pkVar) {
        byte b = this.a;
    }

    @Override
    public final void onSeekStarted(pk pkVar) {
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
                    ug7 ug7Var = this.c;
                    if (i != 4 && ((i != 1 && i != 2) || !z || ug7Var.b0 < 0.999f)) {
                        b0d b0dVar = mediaController2.m0;
                        if (b0dVar != null && mediaController2.x0 != 0.0f && (i == 3 || i == 1)) {
                            mediaController2.m0.p0((int) (((float) b0dVar.U()) * mediaController2.x0), false);
                            mediaController2.x0 = 0.0f;
                        }
                    } else {
                        ug7Var.b0 = 1.0f;
                        v18.f(ug7Var.K1).k(151, Integer.valueOf(ug7Var.f1()), 0);
                        if (!mediaController2.Y()) {
                            if (!arrayList.isEmpty() && (arrayList.size() > 1 || !ug7.W4(ug7Var.k))) {
                                mediaController2.S(true);
                            } else {
                                mediaController2.l(true, mediaController2.C(), ug7.W4(ug7Var.k), false);
                            }
                        }
                    }
                    if (mediaController2.m0 != null && hp.w()) {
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
                if (this.d.I0 == null || !PhotoViewer.C0() || PhotoViewer.q0().V2 == null) {
                    return false;
                }
                PhotoViewer.q0().W2 = surfaceTexture;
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
                iy iyVar = mediaController.P0;
                if (iyVar != null) {
                    iyVar.a(f2, 0);
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void c() {
    }

    private final void b(pk pkVar) {
    }

    private final void d(pk pkVar) {
    }

    private final void e(pk pkVar) {
    }

    private final void f(pk pkVar) {
    }

    private final void g(pk pkVar) {
    }

    private final void h(pk pkVar) {
    }

    private final void i(SurfaceTexture surfaceTexture) {
    }

    private final void j(SurfaceTexture surfaceTexture) {
    }

    @Override
    public final void onRenderedFirstFrame(pk pkVar) {
        byte b = this.a;
    }

    private final void a(b0d b0dVar, Exception exc) {
    }

    private final void k(int i, int i2, float f, int i3) {
    }
}

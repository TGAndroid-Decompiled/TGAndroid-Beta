package defpackage;

import android.graphics.SurfaceTexture;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;
public final class ku6 implements acf {
    public final byte a;
    public final int b;
    public final xa7 c;
    public final MediaController d;

    public ku6(MediaController mediaController, int i, xa7 xa7Var, byte b) {
        this.a = b;
        this.d = mediaController;
        this.b = i;
        this.c = xa7Var;
    }

    @Override
    public final void onError(ccf ccfVar, Exception exc) {
        switch (this.a) {
            case 0:
                tg4.g(exc, true);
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
                ry ryVar = mediaController.P0;
                if (ryVar != null && !ryVar.d) {
                    mediaController.Q0 = true;
                    ryVar.setDrawingReady(true);
                    mediaController.R0.setTag(1);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void onSeekFinished(al alVar) {
        byte b = this.a;
    }

    @Override
    public final void onSeekStarted(al alVar) {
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
                    xa7 xa7Var = this.c;
                    if (i != 4 && ((i != 1 && i != 2) || !z || xa7Var.b0 < 0.999f)) {
                        ccf ccfVar = mediaController2.m0;
                        if (ccfVar != null && mediaController2.x0 != 0.0f && (i == 3 || i == 1)) {
                            mediaController2.m0.p0((int) (((float) ccfVar.U()) * mediaController2.x0), false);
                            mediaController2.x0 = 0.0f;
                        }
                    } else {
                        xa7Var.b0 = 1.0f;
                        yv7.f(xa7Var.K1).k(151, Integer.valueOf(xa7Var.j1()), 0);
                        if (!mediaController2.Y()) {
                            if (!arrayList.isEmpty() && (arrayList.size() > 1 || !xa7.e5(xa7Var.k))) {
                                mediaController2.S(true);
                            } else {
                                mediaController2.l(true, mediaController2.C(), xa7.e5(xa7Var.k), false);
                            }
                        }
                    }
                    if (mediaController2.m0 != null && sp.w()) {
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
                if (this.d.I0 == null || !PhotoViewer.D0() || PhotoViewer.s0().V2 == null) {
                    return false;
                }
                PhotoViewer.s0().W2 = surfaceTexture;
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
                ry ryVar = mediaController.P0;
                if (ryVar != null) {
                    ryVar.a(f2, 0);
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void c() {
    }

    private final void b(al alVar) {
    }

    private final void d(al alVar) {
    }

    private final void e(al alVar) {
    }

    private final void f(al alVar) {
    }

    private final void g(al alVar) {
    }

    private final void h(al alVar) {
    }

    private final void i(SurfaceTexture surfaceTexture) {
    }

    private final void j(SurfaceTexture surfaceTexture) {
    }

    private final void a(ccf ccfVar, Exception exc) {
    }

    @Override
    public final void onRenderedFirstFrame(al alVar) {
        byte b = this.a;
    }

    private final void k(int i, int i2, float f, int i3) {
    }
}

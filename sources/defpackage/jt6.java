package defpackage;

import android.graphics.SurfaceTexture;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;
public final class jt6 implements rnc {
    public final byte a;
    public final int b;
    public final ca7 c;
    public final MediaController d;

    public jt6(MediaController mediaController, int i, ca7 ca7Var, byte b) {
        this.a = b;
        this.d = mediaController;
        this.b = i;
        this.c = ca7Var;
    }

    @Override
    public final void onError(tnc tncVar, Exception exc) {
        switch (this.a) {
            case 0:
                lf4.g(exc, true);
                return;
            default:
                return;
        }
    }

    @Override
    public final void onRenderedFirstFrame() {
        switch (this.a) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.J1;
                MediaController mediaController = this.d;
                mediaController.E();
                fy fyVar = mediaController.M0;
                if (fyVar != null && !fyVar.d) {
                    mediaController.N0 = true;
                    fyVar.setDrawingReady(true);
                    mediaController.O0.setTag(1);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void onSeekFinished(nk nkVar) {
        byte b = this.a;
    }

    @Override
    public final void onSeekStarted(nk nkVar) {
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
                    mediaController.G0(this.c, null, true, z, i);
                    return;
                }
                return;
            default:
                MediaController mediaController2 = this.d;
                ArrayList arrayList = mediaController2.S0;
                if (i2 == mediaController2.n0) {
                    ca7 ca7Var = this.c;
                    if (i != 4 && ((i != 1 && i != 2) || !z || ca7Var.b0 < 0.999f)) {
                        tnc tncVar = mediaController2.j0;
                        if (tncVar != null && mediaController2.u0 != 0.0f && (i == 3 || i == 1)) {
                            mediaController2.j0.p0((int) (((float) tncVar.U()) * mediaController2.u0), false);
                            mediaController2.u0 = 0.0f;
                        }
                    } else {
                        ca7Var.b0 = 1.0f;
                        ru7.f(ca7Var.K1).k(151, Integer.valueOf(ca7Var.f1()), 0);
                        if (!mediaController2.Z()) {
                            if (!arrayList.isEmpty() && (arrayList.size() > 1 || !ca7.R4(ca7Var.k))) {
                                mediaController2.T(true);
                            } else {
                                mediaController2.l(true, mediaController2.C(), ca7.R4(ca7Var.k), false);
                            }
                        }
                    }
                    if (mediaController2.j0 != null && fp.w()) {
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
                fy fyVar = mediaController.M0;
                if (fyVar != null) {
                    fyVar.a(f2, 0);
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void c() {
    }

    private final void b(nk nkVar) {
    }

    private final void d(nk nkVar) {
    }

    private final void e(nk nkVar) {
    }

    private final void f(nk nkVar) {
    }

    private final void g(nk nkVar) {
    }

    private final void h(nk nkVar) {
    }

    private final void i(SurfaceTexture surfaceTexture) {
    }

    private final void j(SurfaceTexture surfaceTexture) {
    }

    private final void a(tnc tncVar, Exception exc) {
    }

    @Override
    public final void onRenderedFirstFrame(nk nkVar) {
        byte b = this.a;
    }

    private final void k(int i, int i2, float f, int i3) {
    }
}

package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;
public final class kr8 extends b0d {
    public final byte u0;
    public final r18 v0;

    public kr8(r18 r18Var, byte b) {
        this.u0 = b;
        this.v0 = r18Var;
    }

    @Override
    public final void f0() {
        byte b = this.u0;
        r18 r18Var = this.v0;
        switch (b) {
            case 0:
                super.f0();
                PhotoViewer photoViewer = (PhotoViewer) r18Var;
                if (photoViewer.w4 == 0) {
                    photoViewer.q1(false);
                }
                if (!photoViewer.Y8) {
                    hp.F(S());
                    hp.z(false);
                    return;
                }
                return;
            default:
                super.f0();
                ((SecretMediaViewer) r18Var).Y.a(false, true);
                return;
        }
    }

    @Override
    public final void g0() {
        byte b = this.u0;
        r18 r18Var = this.v0;
        switch (b) {
            case 0:
                super.g0();
                PhotoViewer photoViewer = (PhotoViewer) r18Var;
                Drawable[] drawableArr = PhotoViewer.i9;
                photoViewer.q1(true);
                if (!photoViewer.Y8) {
                    hp.F(S());
                    hp.z(true);
                    return;
                }
                return;
            default:
                super.g0();
                ((SecretMediaViewer) r18Var).Y.a(true, true);
                return;
        }
    }

    @Override
    public final void o0(long j) {
        switch (this.u0) {
            case 0:
                p0(j, false);
                PhotoViewer photoViewer = (PhotoViewer) this.v0;
                if (photoViewer.v1) {
                    photoViewer.B1(j);
                }
                if (!photoViewer.Y8) {
                    hp.F(j);
                    return;
                }
                return;
            default:
                super.o0(j);
                return;
        }
    }

    @Override
    public final void onRenderedFirstFrame() {
        bv8 j;
        switch (this.u0) {
            case 0:
                super.onRenderedFirstFrame();
                PhotoViewer photoViewer = (PhotoViewer) this.v0;
                boolean z = true;
                photoViewer.V = true;
                if (photoViewer.H2) {
                    photoViewer.i0.invalidate();
                }
                photoViewer.N2();
                if (!hp.w() && !photoViewer.r) {
                    z = false;
                }
                s0(z);
                if (!photoViewer.Y8) {
                    hp.F(S());
                    vc4 vc4Var = this.d;
                    float f = 1.0f;
                    if (vc4Var != null && (j = vc4Var.j()) != null) {
                        f = j.a;
                    }
                    hp.B(f);
                    return;
                }
                return;
            default:
                super.onRenderedFirstFrame();
                return;
        }
    }

    @Override
    public final void t0(boolean z) {
        switch (this.u0) {
            case 1:
                super.t0(z);
                ((SecretMediaViewer) this.v0).Y.a(z, true);
                return;
            default:
                super.t0(z);
                return;
        }
    }

    @Override
    public final void u0(float f) {
        switch (this.u0) {
            case 0:
                super.u0(f);
                if (!((PhotoViewer) this.v0).Y8) {
                    hp.B(f);
                    return;
                }
                return;
            default:
                super.u0(f);
                return;
        }
    }
}

package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;
public final class si8 extends inc {
    public final byte o0;
    public final ut7 p0;

    public si8(ut7 ut7Var, byte b) {
        this.o0 = b;
        this.p0 = ut7Var;
    }

    @Override
    public final void f0() {
        byte b = this.o0;
        ut7 ut7Var = this.p0;
        switch (b) {
            case 0:
                super.f0();
                PhotoViewer photoViewer = (PhotoViewer) ut7Var;
                if (photoViewer.t4 == 0) {
                    photoViewer.q1(false);
                }
                if (!photoViewer.U8) {
                    yo.F(S());
                    yo.z(false);
                    return;
                }
                return;
            default:
                super.f0();
                ((SecretMediaViewer) ut7Var).V.a(false, true);
                return;
        }
    }

    @Override
    public final void g0() {
        byte b = this.o0;
        ut7 ut7Var = this.p0;
        switch (b) {
            case 0:
                super.g0();
                PhotoViewer photoViewer = (PhotoViewer) ut7Var;
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.q1(true);
                if (!photoViewer.U8) {
                    yo.F(S());
                    yo.z(true);
                    return;
                }
                return;
            default:
                super.g0();
                ((SecretMediaViewer) ut7Var).V.a(true, true);
                return;
        }
    }

    @Override
    public final void o0(long j) {
        switch (this.o0) {
            case 0:
                p0(j, false);
                PhotoViewer photoViewer = (PhotoViewer) this.p0;
                if (photoViewer.s1) {
                    photoViewer.B1(j);
                }
                if (!photoViewer.U8) {
                    yo.F(j);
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
        im8 j;
        switch (this.o0) {
            case 0:
                super.onRenderedFirstFrame();
                PhotoViewer photoViewer = (PhotoViewer) this.p0;
                boolean z = true;
                photoViewer.S = true;
                if (photoViewer.E2) {
                    photoViewer.f0.invalidate();
                }
                photoViewer.N2();
                if (!yo.w() && !photoViewer.r) {
                    z = false;
                }
                s0(z);
                if (!photoViewer.U8) {
                    yo.F(S());
                    x84 x84Var = this.d;
                    float f = 1.0f;
                    if (x84Var != null && (j = x84Var.j()) != null) {
                        f = j.a;
                    }
                    yo.B(f);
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
        switch (this.o0) {
            case 1:
                super.t0(z);
                ((SecretMediaViewer) this.p0).V.a(z, true);
                return;
            default:
                super.t0(z);
                return;
        }
    }

    @Override
    public final void u0(float f) {
        switch (this.o0) {
            case 0:
                super.u0(f);
                if (!((PhotoViewer) this.p0).U8) {
                    yo.B(f);
                    return;
                }
                return;
            default:
                super.u0(f);
                return;
        }
    }
}

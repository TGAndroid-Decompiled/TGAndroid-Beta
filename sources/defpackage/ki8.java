package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;
public final class ki8 extends bnc {
    public final byte o0;
    public final nt7 p0;

    public ki8(nt7 nt7Var, byte b) {
        this.o0 = b;
        this.p0 = nt7Var;
    }

    @Override
    public final void f0() {
        byte b = this.o0;
        nt7 nt7Var = this.p0;
        switch (b) {
            case 0:
                super.f0();
                PhotoViewer photoViewer = (PhotoViewer) nt7Var;
                if (photoViewer.t4 == 0) {
                    photoViewer.q1(false);
                }
                if (!photoViewer.U8) {
                    to.F(S());
                    to.z(false);
                    return;
                }
                return;
            default:
                super.f0();
                ((SecretMediaViewer) nt7Var).V.a(false, true);
                return;
        }
    }

    @Override
    public final void g0() {
        byte b = this.o0;
        nt7 nt7Var = this.p0;
        switch (b) {
            case 0:
                super.g0();
                PhotoViewer photoViewer = (PhotoViewer) nt7Var;
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.q1(true);
                if (!photoViewer.U8) {
                    to.F(S());
                    to.z(true);
                    return;
                }
                return;
            default:
                super.g0();
                ((SecretMediaViewer) nt7Var).V.a(true, true);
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
                    to.F(j);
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
        bm8 i;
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
                if (!to.w() && !photoViewer.r) {
                    z = false;
                }
                s0(z);
                if (!photoViewer.U8) {
                    to.F(S());
                    t84 t84Var = this.d;
                    float f = 1.0f;
                    if (t84Var != null && (i = t84Var.i()) != null) {
                        f = i.a;
                    }
                    to.B(f);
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
                    to.B(f);
                    return;
                }
                return;
            default:
                super.u0(f);
                return;
        }
    }
}

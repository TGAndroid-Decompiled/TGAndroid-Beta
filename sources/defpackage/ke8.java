package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;
public final class ke8 extends mic {
    public final byte n0;
    public final kp7 o0;

    public ke8(kp7 kp7Var, byte b) {
        this.n0 = b;
        this.o0 = kp7Var;
    }

    @Override
    public final void f0() {
        byte b = this.n0;
        kp7 kp7Var = this.o0;
        switch (b) {
            case 0:
                super.f0();
                PhotoViewer photoViewer = (PhotoViewer) kp7Var;
                if (photoViewer.t4 == 0) {
                    photoViewer.q1(false);
                }
                if (!photoViewer.U8) {
                    gp.F(S());
                    gp.z(false);
                    return;
                }
                return;
            default:
                super.f0();
                ((SecretMediaViewer) kp7Var).V.a(false, true);
                return;
        }
    }

    @Override
    public final void g0() {
        byte b = this.n0;
        kp7 kp7Var = this.o0;
        switch (b) {
            case 0:
                super.g0();
                PhotoViewer photoViewer = (PhotoViewer) kp7Var;
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.q1(true);
                if (!photoViewer.U8) {
                    gp.F(S());
                    gp.z(true);
                    return;
                }
                return;
            default:
                super.g0();
                ((SecretMediaViewer) kp7Var).V.a(true, true);
                return;
        }
    }

    @Override
    public final void o0(long j) {
        switch (this.n0) {
            case 0:
                p0(j, false);
                PhotoViewer photoViewer = (PhotoViewer) this.o0;
                if (photoViewer.s1) {
                    photoViewer.B1(j);
                }
                if (!photoViewer.U8) {
                    gp.F(j);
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
        zh8 f;
        switch (this.n0) {
            case 0:
                super.onRenderedFirstFrame();
                PhotoViewer photoViewer = (PhotoViewer) this.o0;
                boolean z = true;
                photoViewer.S = true;
                if (photoViewer.E2) {
                    photoViewer.f0.invalidate();
                }
                photoViewer.N2();
                if (!gp.w() && !photoViewer.r) {
                    z = false;
                }
                s0(z);
                if (!photoViewer.U8) {
                    gp.F(S());
                    v74 v74Var = this.d;
                    float f2 = 1.0f;
                    if (v74Var != null && (f = v74Var.f()) != null) {
                        f2 = f.a;
                    }
                    gp.B(f2);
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
        switch (this.n0) {
            case 1:
                super.t0(z);
                ((SecretMediaViewer) this.o0).V.a(z, true);
                return;
            default:
                super.t0(z);
                return;
        }
    }

    @Override
    public final void u0(float f) {
        switch (this.n0) {
            case 0:
                super.u0(f);
                if (!((PhotoViewer) this.o0).U8) {
                    gp.B(f);
                    return;
                }
                return;
            default:
                super.u0(f);
                return;
        }
    }
}

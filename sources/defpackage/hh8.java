package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;
public final class hh8 extends bof {
    public final byte v0;
    public final ss7 w0;

    public hh8(ss7 ss7Var, byte b) {
        this.v0 = b;
        this.w0 = ss7Var;
    }

    @Override
    public final void f0() {
        byte b = this.v0;
        ss7 ss7Var = this.w0;
        switch (b) {
            case 0:
                super.f0();
                PhotoViewer photoViewer = (PhotoViewer) ss7Var;
                if (photoViewer.w4 == 0) {
                    photoViewer.r1(false);
                }
                if (!photoViewer.c9) {
                    up.H(S());
                    up.B(false);
                    return;
                }
                return;
            default:
                super.f0();
                ((SecretMediaViewer) ss7Var).Y.a(false, true);
                return;
        }
    }

    @Override
    public final void g0() {
        byte b = this.v0;
        ss7 ss7Var = this.w0;
        switch (b) {
            case 0:
                super.g0();
                PhotoViewer photoViewer = (PhotoViewer) ss7Var;
                Drawable[] drawableArr = PhotoViewer.m9;
                photoViewer.r1(true);
                if (!photoViewer.c9) {
                    up.H(S());
                    up.B(true);
                    return;
                }
                return;
            default:
                super.g0();
                ((SecretMediaViewer) ss7Var).Y.a(true, true);
                return;
        }
    }

    @Override
    public final void o0(long j) {
        switch (this.v0) {
            case 0:
                p0(j, false);
                PhotoViewer photoViewer = (PhotoViewer) this.w0;
                if (photoViewer.v1) {
                    photoViewer.C1(j);
                }
                if (!photoViewer.c9) {
                    up.H(j);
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
        xk8 j;
        switch (this.v0) {
            case 0:
                super.onRenderedFirstFrame();
                PhotoViewer photoViewer = (PhotoViewer) this.w0;
                boolean z = true;
                photoViewer.V = true;
                if (photoViewer.H2) {
                    photoViewer.i0.invalidate();
                }
                photoViewer.P2();
                if (!up.x() && !photoViewer.r) {
                    z = false;
                }
                s0(z);
                if (!photoViewer.c9) {
                    up.H(S());
                    e84 e84Var = this.d;
                    float f = 1.0f;
                    if (e84Var != null && (j = e84Var.j()) != null) {
                        f = j.a;
                    }
                    up.D(f);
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
        switch (this.v0) {
            case 1:
                super.t0(z);
                ((SecretMediaViewer) this.w0).Y.a(z, true);
                return;
            default:
                super.t0(z);
                return;
        }
    }

    @Override
    public final void u0(float f) {
        switch (this.v0) {
            case 0:
                super.u0(f);
                if (!((PhotoViewer) this.w0).c9) {
                    up.D(f);
                    return;
                }
                return;
            default:
                super.u0(f);
                return;
        }
    }
}

package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;
public final class us8 extends rle {
    public final byte v0;
    public final a38 w0;

    public us8(a38 a38Var, byte b) {
        this.v0 = b;
        this.w0 = a38Var;
    }

    @Override
    public final void f0() {
        byte b = this.v0;
        a38 a38Var = this.w0;
        switch (b) {
            case 0:
                super.f0();
                PhotoViewer photoViewer = (PhotoViewer) a38Var;
                if (photoViewer.w4 == 0) {
                    photoViewer.r1(false);
                }
                if (!photoViewer.Y8) {
                    fq.F(S());
                    fq.z(false);
                    return;
                }
                return;
            default:
                super.f0();
                ((SecretMediaViewer) a38Var).Y.a(false, true);
                return;
        }
    }

    @Override
    public final void g0() {
        byte b = this.v0;
        a38 a38Var = this.w0;
        switch (b) {
            case 0:
                super.g0();
                PhotoViewer photoViewer = (PhotoViewer) a38Var;
                Drawable[] drawableArr = PhotoViewer.i9;
                photoViewer.r1(true);
                if (!photoViewer.Y8) {
                    fq.F(S());
                    fq.z(true);
                    return;
                }
                return;
            default:
                super.g0();
                ((SecretMediaViewer) a38Var).Y.a(true, true);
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
                if (!photoViewer.Y8) {
                    fq.F(j);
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
        jw8 k;
        switch (this.v0) {
            case 0:
                super.onRenderedFirstFrame();
                PhotoViewer photoViewer = (PhotoViewer) this.w0;
                boolean z = true;
                photoViewer.V = true;
                if (photoViewer.H2) {
                    photoViewer.i0.invalidate();
                }
                photoViewer.O2();
                if (!fq.w() && !photoViewer.r) {
                    z = false;
                }
                s0(z);
                if (!photoViewer.Y8) {
                    fq.F(S());
                    td4 td4Var = this.d;
                    float f = 1.0f;
                    if (td4Var != null && (k = td4Var.k()) != null) {
                        f = k.a;
                    }
                    fq.B(f);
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
                if (!((PhotoViewer) this.w0).Y8) {
                    fq.B(f);
                    return;
                }
                return;
            default:
                super.u0(f);
                return;
        }
    }
}

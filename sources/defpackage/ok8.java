package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;
public final class ok8 extends mpc {
    public final byte p0;
    public final kv7 q0;

    public ok8(kv7 kv7Var, byte b) {
        this.p0 = b;
        this.q0 = kv7Var;
    }

    @Override
    public final void f0() {
        byte b = this.p0;
        kv7 kv7Var = this.q0;
        switch (b) {
            case 0:
                super.f0();
                PhotoViewer photoViewer = (PhotoViewer) kv7Var;
                if (photoViewer.t4 == 0) {
                    photoViewer.q1(false);
                }
                if (!photoViewer.V8) {
                    gp.F(S());
                    gp.z(false);
                    return;
                }
                return;
            default:
                super.f0();
                ((SecretMediaViewer) kv7Var).V.a(false, true);
                return;
        }
    }

    @Override
    public final void g0() {
        byte b = this.p0;
        kv7 kv7Var = this.q0;
        switch (b) {
            case 0:
                super.g0();
                PhotoViewer photoViewer = (PhotoViewer) kv7Var;
                Drawable[] drawableArr = PhotoViewer.f9;
                photoViewer.q1(true);
                if (!photoViewer.V8) {
                    gp.F(S());
                    gp.z(true);
                    return;
                }
                return;
            default:
                super.g0();
                ((SecretMediaViewer) kv7Var).V.a(true, true);
                return;
        }
    }

    @Override
    public final void o0(long j) {
        switch (this.p0) {
            case 0:
                p0(j, false);
                PhotoViewer photoViewer = (PhotoViewer) this.q0;
                if (photoViewer.s1) {
                    photoViewer.B1(j);
                }
                if (!photoViewer.V8) {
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
        fo8 e;
        switch (this.p0) {
            case 0:
                super.onRenderedFirstFrame();
                PhotoViewer photoViewer = (PhotoViewer) this.q0;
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
                if (!photoViewer.V8) {
                    gp.F(S());
                    o94 o94Var = this.d;
                    float f = 1.0f;
                    if (o94Var != null && (e = o94Var.e()) != null) {
                        f = e.a;
                    }
                    gp.B(f);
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
        switch (this.p0) {
            case 1:
                super.t0(z);
                ((SecretMediaViewer) this.q0).V.a(z, true);
                return;
            default:
                super.t0(z);
                return;
        }
    }

    @Override
    public final void u0(float f) {
        switch (this.p0) {
            case 0:
                super.u0(f);
                if (!((PhotoViewer) this.q0).V8) {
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

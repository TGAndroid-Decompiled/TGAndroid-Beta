package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;
public final class lm8 extends ctc {
    public final byte q0;
    public final tw7 r0;

    public lm8(tw7 tw7Var, byte b) {
        this.q0 = b;
        this.r0 = tw7Var;
    }

    @Override
    public final void f0() {
        byte b = this.q0;
        tw7 tw7Var = this.r0;
        switch (b) {
            case 0:
                super.f0();
                PhotoViewer photoViewer = (PhotoViewer) tw7Var;
                if (photoViewer.t4 == 0) {
                    photoViewer.r1(false);
                }
                if (!photoViewer.V8) {
                    gp.F(S());
                    gp.z(false);
                    return;
                }
                return;
            default:
                super.f0();
                ((SecretMediaViewer) tw7Var).V.a(false, true);
                return;
        }
    }

    @Override
    public final void g0() {
        byte b = this.q0;
        tw7 tw7Var = this.r0;
        switch (b) {
            case 0:
                super.g0();
                PhotoViewer photoViewer = (PhotoViewer) tw7Var;
                Drawable[] drawableArr = PhotoViewer.f9;
                photoViewer.r1(true);
                if (!photoViewer.V8) {
                    gp.F(S());
                    gp.z(true);
                    return;
                }
                return;
            default:
                super.g0();
                ((SecretMediaViewer) tw7Var).V.a(true, true);
                return;
        }
    }

    @Override
    public final void o0(long j) {
        switch (this.q0) {
            case 0:
                p0(j, false);
                PhotoViewer photoViewer = (PhotoViewer) this.r0;
                if (photoViewer.s1) {
                    photoViewer.C1(j);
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
        bq8 f;
        switch (this.q0) {
            case 0:
                super.onRenderedFirstFrame();
                PhotoViewer photoViewer = (PhotoViewer) this.r0;
                boolean z = true;
                photoViewer.S = true;
                if (photoViewer.E2) {
                    photoViewer.f0.invalidate();
                }
                photoViewer.O2();
                if (!gp.w() && !photoViewer.r) {
                    z = false;
                }
                s0(z);
                if (!photoViewer.V8) {
                    gp.F(S());
                    o94 o94Var = this.d;
                    float f2 = 1.0f;
                    if (o94Var != null && (f = o94Var.f()) != null) {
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
        switch (this.q0) {
            case 1:
                super.t0(z);
                ((SecretMediaViewer) this.r0).V.a(z, true);
                return;
            default:
                super.t0(z);
                return;
        }
    }

    @Override
    public final void u0(float f) {
        switch (this.q0) {
            case 0:
                super.u0(f);
                if (!((PhotoViewer) this.r0).V8) {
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

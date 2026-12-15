package defpackage;

import android.view.View;
public final class ni5 implements View.OnClickListener {
    public final byte a;
    public final zi5 b;

    public ni5(zi5 zi5Var, byte b) {
        this.a = b;
        this.b = zi5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        zi5 zi5Var = this.b;
        switch (b) {
            case 0:
                zi5Var.Y = null;
                zi5Var.a0.b();
                zi5Var.h.b();
                zi5Var.n0();
                zi5Var.x0();
                zi5Var.y0();
                return;
            case 1:
                zi5Var.f.r.clearFocus();
                zi5Var.f.r.requestFocus();
                bm.H3(zi5Var.f.r);
                return;
            case 2:
                zi5Var.t0();
                return;
            case 3:
                zi5Var.s0(zi5Var.p0());
                return;
            default:
                zi5Var.s0(zi5Var.p0());
                return;
        }
    }
}

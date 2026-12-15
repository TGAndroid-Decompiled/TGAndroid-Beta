package defpackage;

import android.view.View;
public final class qi5 implements View.OnClickListener {
    public final byte a;
    public final cj5 b;

    public qi5(cj5 cj5Var, byte b) {
        this.a = b;
        this.b = cj5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        cj5 cj5Var = this.b;
        switch (b) {
            case 0:
                cj5Var.Y = null;
                cj5Var.a0.b();
                cj5Var.h.b();
                cj5Var.n0();
                cj5Var.x0();
                cj5Var.y0();
                return;
            case 1:
                cj5Var.f.r.clearFocus();
                cj5Var.f.r.requestFocus();
                bm.H3(cj5Var.f.r);
                return;
            case 2:
                cj5Var.t0();
                return;
            case 3:
                cj5Var.s0(cj5Var.p0());
                return;
            default:
                cj5Var.s0(cj5Var.p0());
                return;
        }
    }
}

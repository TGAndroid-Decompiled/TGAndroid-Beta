package defpackage;

import android.view.View;
public final class dj5 implements View.OnClickListener {
    public final byte a;
    public final pj5 b;

    public dj5(pj5 pj5Var, byte b) {
        this.a = b;
        this.b = pj5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        pj5 pj5Var = this.b;
        switch (b) {
            case 0:
                pj5Var.Y = null;
                pj5Var.a0.b();
                pj5Var.h.b();
                pj5Var.m0();
                pj5Var.x0();
                pj5Var.y0();
                return;
            case 1:
                pj5Var.f.r.clearFocus();
                pj5Var.f.r.requestFocus();
                bm.I3(pj5Var.f.r);
                return;
            case 2:
                pj5Var.t0();
                return;
            case 3:
                pj5Var.s0(pj5Var.p0());
                return;
            default:
                pj5Var.s0(pj5Var.p0());
                return;
        }
    }
}

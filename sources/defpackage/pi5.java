package defpackage;

import android.view.View;
public final class pi5 implements View.OnClickListener {
    public final byte a;
    public final bj5 b;

    public pi5(bj5 bj5Var, byte b) {
        this.a = b;
        this.b = bj5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        bj5 bj5Var = this.b;
        switch (b) {
            case 0:
                bj5Var.Y = null;
                bj5Var.a0.b();
                bj5Var.h.b();
                bj5Var.n0();
                bj5Var.x0();
                bj5Var.y0();
                return;
            case 1:
                bj5Var.f.r.clearFocus();
                bj5Var.f.r.requestFocus();
                bm.H3(bj5Var.f.r);
                return;
            case 2:
                bj5Var.t0();
                return;
            case 3:
                bj5Var.s0(bj5Var.p0());
                return;
            default:
                bj5Var.s0(bj5Var.p0());
                return;
        }
    }
}

package defpackage;

import android.view.View;
public final class si5 implements View.OnClickListener {
    public final byte a;
    public final ej5 b;

    public si5(ej5 ej5Var, byte b) {
        this.a = b;
        this.b = ej5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ej5 ej5Var = this.b;
        switch (b) {
            case 0:
                ej5Var.Y = null;
                ej5Var.a0.b();
                ej5Var.h.b();
                ej5Var.n0();
                ej5Var.x0();
                ej5Var.y0();
                return;
            case 1:
                ej5Var.f.r.clearFocus();
                ej5Var.f.r.requestFocus();
                bm.H3(ej5Var.f.r);
                return;
            case 2:
                ej5Var.t0();
                return;
            case 3:
                ej5Var.s0(ej5Var.p0());
                return;
            default:
                ej5Var.s0(ej5Var.p0());
                return;
        }
    }
}

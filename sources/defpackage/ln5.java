package defpackage;

import android.view.View;
public final class ln5 implements View.OnClickListener {
    public final byte a;
    public final xn5 b;

    public ln5(xn5 xn5Var, byte b) {
        this.a = b;
        this.b = xn5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        xn5 xn5Var = this.b;
        switch (b) {
            case 0:
                xn5Var.b0 = null;
                xn5Var.d0.b();
                xn5Var.h.b();
                xn5Var.t0();
                xn5Var.E0();
                xn5Var.F0();
                return;
            case 1:
                xn5Var.f.r.clearFocus();
                xn5Var.f.r.requestFocus();
                cm.H3(xn5Var.f.r);
                return;
            case 2:
                xn5Var.A0();
                return;
            case 3:
                xn5Var.y0(xn5Var.v0());
                return;
            default:
                xn5Var.y0(xn5Var.v0());
                return;
        }
    }
}

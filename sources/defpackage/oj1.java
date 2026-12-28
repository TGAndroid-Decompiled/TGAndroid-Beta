package defpackage;

import android.view.View;
public final class oj1 implements View.OnClickListener {
    public final byte a;
    public final uj1 b;

    public oj1(uj1 uj1Var, byte b) {
        this.a = b;
        this.b = uj1Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        boolean z = true;
        uj1 uj1Var = this.b;
        switch (b) {
            case 0:
                uj1Var.n0(view);
                return;
            case 1:
                ou5 ou5Var = uj1Var.w;
                if (uj1Var.y == null) {
                    z = false;
                }
                ou5Var.n(z, new lj1(uj1Var, (byte) 0), new n1(uj1Var, (byte) 11), 0);
                uj1Var.N.I(0);
                uj1Var.N.L(43);
                uj1Var.h.d();
                return;
            case 2:
                if (!uj1Var.n0) {
                    uj1Var.s0();
                    return;
                } else if (uj1Var.e0) {
                    uj1Var.e0 = false;
                    uj1Var.u0();
                    return;
                } else {
                    return;
                }
            default:
                if (!uj1Var.e0) {
                    uj1Var.e0 = true;
                    uj1Var.u0();
                    return;
                }
                return;
        }
    }
}

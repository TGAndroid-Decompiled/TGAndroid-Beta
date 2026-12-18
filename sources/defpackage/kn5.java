package defpackage;

import android.view.View;
public final class kn5 implements ly4, wd, i68 {
    public final byte a;
    public final xn5 b;

    public kn5(xn5 xn5Var, byte b) {
        this.a = b;
        this.b = xn5Var;
    }

    @Override
    public final cod J0(View view, cod codVar) {
        int i = cm.I0(codVar, false).d;
        xn5 xn5Var = this.b;
        xn5Var.q0 = i;
        ga1 ga1Var = xn5Var.J;
        if (ga1Var != null) {
            ga1Var.setPadding(0, 0, 0, i);
        }
        xn5Var.s0();
        xn5Var.q0();
        return cod.b;
    }

    @Override
    public final void a(int i) {
        xn5 xn5Var = this.b;
        xn5Var.b.a(Math.min(i, xn5Var.g0));
    }

    @Override
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        xn5 xn5Var = this.b;
        switch (b) {
            case 1:
                xn5Var.A0();
                return;
            default:
                xn5Var.finishFragment();
                return;
        }
    }
}

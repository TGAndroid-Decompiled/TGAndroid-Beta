package defpackage;

import android.view.View;
public final class ri5 implements qu4, vd, yz7 {
    public final byte a;
    public final ej5 b;

    public ri5(ej5 ej5Var, byte b) {
        this.a = b;
        this.b = ej5Var;
    }

    @Override
    public final void a(int i) {
        ej5 ej5Var = this.b;
        ej5Var.b.a(Math.min(i, ej5Var.d0));
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        ej5 ej5Var = this.b;
        switch (b) {
            case 1:
                ej5Var.t0();
                return;
            default:
                ej5Var.finishFragment();
                return;
        }
    }

    @Override
    public final rdd r1(View view, rdd rddVar) {
        int i = bm.I0(rddVar, false).d;
        ej5 ej5Var = this.b;
        ej5Var.n0 = i;
        p91 p91Var = ej5Var.G;
        if (p91Var != null) {
            p91Var.setPadding(0, 0, 0, i);
        }
        ej5Var.m0();
        ej5Var.k0();
        return rdd.b;
    }
}

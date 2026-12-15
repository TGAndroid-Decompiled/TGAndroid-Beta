package defpackage;

import android.view.View;
public final class pi5 implements qu4, vd, wz7 {
    public final byte a;
    public final cj5 b;

    public pi5(cj5 cj5Var, byte b) {
        this.a = b;
        this.b = cj5Var;
    }

    @Override
    public final void a(int i) {
        cj5 cj5Var = this.b;
        cj5Var.b.a(Math.min(i, cj5Var.d0));
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        cj5 cj5Var = this.b;
        switch (b) {
            case 1:
                cj5Var.t0();
                return;
            default:
                cj5Var.finishFragment();
                return;
        }
    }

    @Override
    public final pdd r1(View view, pdd pddVar) {
        int i = bm.I0(pddVar, false).d;
        cj5 cj5Var = this.b;
        cj5Var.n0 = i;
        p91 p91Var = cj5Var.G;
        if (p91Var != null) {
            p91Var.setPadding(0, 0, 0, i);
        }
        cj5Var.m0();
        cj5Var.k0();
        return pdd.b;
    }
}

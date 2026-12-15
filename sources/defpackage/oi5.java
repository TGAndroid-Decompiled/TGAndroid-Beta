package defpackage;

import android.view.View;
public final class oi5 implements pu4, vd, vz7 {
    public final byte a;
    public final bj5 b;

    public oi5(bj5 bj5Var, byte b) {
        this.a = b;
        this.b = bj5Var;
    }

    @Override
    public final void a(int i) {
        bj5 bj5Var = this.b;
        bj5Var.b.a(Math.min(i, bj5Var.d0));
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        bj5 bj5Var = this.b;
        switch (b) {
            case 1:
                bj5Var.t0();
                return;
            default:
                bj5Var.finishFragment();
                return;
        }
    }

    @Override
    public final ndd r1(View view, ndd nddVar) {
        int i = bm.I0(nddVar, false).d;
        bj5 bj5Var = this.b;
        bj5Var.n0 = i;
        p91 p91Var = bj5Var.G;
        if (p91Var != null) {
            p91Var.setPadding(0, 0, 0, i);
        }
        bj5Var.m0();
        bj5Var.k0();
        return ndd.b;
    }
}

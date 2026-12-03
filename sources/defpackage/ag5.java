package defpackage;

import android.view.View;
public final class ag5 implements lt4, nd, lw7 {
    public final byte a;
    public final ng5 b;

    public ag5(ng5 ng5Var, byte b) {
        this.a = b;
        this.b = ng5Var;
    }

    @Override
    public final void a(int i) {
        ng5 ng5Var = this.b;
        ng5Var.b.a(Math.min(i, ng5Var.d0));
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        ng5 ng5Var = this.b;
        switch (b) {
            case 1:
                ng5Var.s0();
                return;
            default:
                ng5Var.finishFragment();
                return;
        }
    }

    @Override
    public final d9d p0(View view, d9d d9dVar) {
        int i = pl.I0(d9dVar, false).d;
        ng5 ng5Var = this.b;
        ng5Var.n0 = i;
        b91 b91Var = ng5Var.G;
        if (b91Var != null) {
            b91Var.setPadding(0, 0, 0, i);
        }
        ng5Var.l0();
        ng5Var.j0();
        return d9d.b;
    }
}

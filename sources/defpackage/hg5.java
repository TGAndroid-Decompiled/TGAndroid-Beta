package defpackage;

import android.view.View;
public final class hg5 implements tt4, nd, ux7 {
    public final byte a;
    public final ug5 b;

    public hg5(ug5 ug5Var, byte b) {
        this.a = b;
        this.b = ug5Var;
    }

    @Override
    public final tad A0(View view, tad tadVar) {
        int i = pl.I0(tadVar, false).d;
        ug5 ug5Var = this.b;
        ug5Var.n0 = i;
        b91 b91Var = ug5Var.G;
        if (b91Var != null) {
            b91Var.setPadding(0, 0, 0, i);
        }
        ug5Var.l0();
        ug5Var.j0();
        return tad.b;
    }

    @Override
    public final void a(int i) {
        ug5 ug5Var = this.b;
        ug5Var.b.a(Math.min(i, ug5Var.d0));
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        ug5 ug5Var = this.b;
        switch (b) {
            case 1:
                ug5Var.s0();
                return;
            default:
                ug5Var.finishFragment();
                return;
        }
    }
}

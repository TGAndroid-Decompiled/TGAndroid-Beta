package defpackage;

import android.view.View;
public final class cj5 implements pu4, vd, l18 {
    public final byte a;
    public final pj5 b;

    public cj5(pj5 pj5Var, byte b) {
        this.a = b;
        this.b = pj5Var;
    }

    @Override
    public final bhd N1(View view, bhd bhdVar) {
        int i = bm.J0(bhdVar, false).d;
        pj5 pj5Var = this.b;
        pj5Var.n0 = i;
        m91 m91Var = pj5Var.G;
        if (m91Var != null) {
            m91Var.setPadding(0, 0, 0, i);
        }
        pj5Var.l0();
        pj5Var.j0();
        return bhd.b;
    }

    @Override
    public final void a(int i) {
        pj5 pj5Var = this.b;
        pj5Var.b.a(Math.min(i, pj5Var.d0));
    }

    @Override
    public final void u(de deVar, int i) {
        byte b = this.a;
        pj5 pj5Var = this.b;
        switch (b) {
            case 1:
                pj5Var.t0();
                return;
            default:
                pj5Var.finishFragment();
                return;
        }
    }
}

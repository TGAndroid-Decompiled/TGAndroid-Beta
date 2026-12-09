package defpackage;

import android.view.View;
public final class rh5 implements cu4, vd, gz7 {
    public final byte a;
    public final ei5 b;

    public rh5(ei5 ei5Var, byte b) {
        this.a = b;
        this.b = ei5Var;
    }

    @Override
    public final void a(int i) {
        ei5 ei5Var = this.b;
        ei5Var.b.a(Math.min(i, ei5Var.d0));
    }

    @Override
    public final sbd f0(View view, sbd sbdVar) {
        int i = bm.I0(sbdVar, false).d;
        ei5 ei5Var = this.b;
        ei5Var.n0 = i;
        m91 m91Var = ei5Var.G;
        if (m91Var != null) {
            m91Var.setPadding(0, 0, 0, i);
        }
        ei5Var.l0();
        ei5Var.j0();
        return sbd.b;
    }

    @Override
    public final void m(de deVar, int i) {
        byte b = this.a;
        ei5 ei5Var = this.b;
        switch (b) {
            case 1:
                ei5Var.s0();
                return;
            default:
                ei5Var.finishFragment();
                return;
        }
    }
}

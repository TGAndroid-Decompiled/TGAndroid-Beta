package defpackage;

import android.view.View;
public final class mi5 implements nu4, vd, sz7 {
    public final byte a;
    public final zi5 b;

    public mi5(zi5 zi5Var, byte b) {
        this.a = b;
        this.b = zi5Var;
    }

    @Override
    public final void a(int i) {
        zi5 zi5Var = this.b;
        zi5Var.b.a(Math.min(i, zi5Var.d0));
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        zi5 zi5Var = this.b;
        switch (b) {
            case 1:
                zi5Var.t0();
                return;
            default:
                zi5Var.finishFragment();
                return;
        }
    }

    @Override
    public final edd r1(View view, edd eddVar) {
        int i = bm.I0(eddVar, false).d;
        zi5 zi5Var = this.b;
        zi5Var.n0 = i;
        p91 p91Var = zi5Var.G;
        if (p91Var != null) {
            p91Var.setPadding(0, 0, 0, i);
        }
        zi5Var.m0();
        zi5Var.k0();
        return edd.b;
    }
}

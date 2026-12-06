package defpackage;

import android.view.View;
public final class ng5 implements xt4, td, by7 {
    public final byte a;
    public final ah5 b;

    public ng5(ah5 ah5Var, byte b) {
        this.a = b;
        this.b = ah5Var;
    }

    @Override
    public final void a(int i) {
        ah5 ah5Var = this.b;
        ah5Var.b.a(Math.min(i, ah5Var.d0));
    }

    @Override
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        ah5 ah5Var = this.b;
        switch (b) {
            case 1:
                ah5Var.s0();
                return;
            default:
                ah5Var.finishFragment();
                return;
        }
    }

    @Override
    public final zad w0(View view, zad zadVar) {
        int i = ul.I0(zadVar, false).d;
        ah5 ah5Var = this.b;
        ah5Var.n0 = i;
        g91 g91Var = ah5Var.G;
        if (g91Var != null) {
            g91Var.setPadding(0, 0, 0, i);
        }
        ah5Var.l0();
        ah5Var.j0();
        return zad.b;
    }
}

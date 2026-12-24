package defpackage;

import android.view.View;
public final class p81 implements ph9 {
    public final bi9 a;
    public final q81 b;

    public p81(q81 q81Var, bi9 bi9Var) {
        this.b = q81Var;
        this.a = bi9Var;
    }

    @Override
    public final void e(int i, View view) {
        g91 g91Var = this.b.f;
        bi9 bi9Var = this.a;
        r81 r81Var = (r81) bi9Var.getAdapter();
        z81 z81Var = (z81) r81Var.e.get(i);
        if (view instanceof nua) {
            int i2 = g91.H;
            g91Var.c(z81Var, (b91) r81Var, bi9Var);
            return;
        }
        v81 v81Var = g91Var.G;
        if (v81Var != null) {
            v81Var.d(z81Var.c, z81Var.d, false);
        }
    }
}

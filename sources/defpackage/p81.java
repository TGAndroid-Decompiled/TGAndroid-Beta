package defpackage;

import android.view.View;
public final class p81 implements me9 {
    public final ye9 a;
    public final q81 b;

    public p81(q81 q81Var, ye9 ye9Var) {
        this.b = q81Var;
        this.a = ye9Var;
    }

    @Override
    public final void d(int i, View view) {
        g91 g91Var = this.b.f;
        ye9 ye9Var = this.a;
        r81 r81Var = (r81) ye9Var.getAdapter();
        z81 z81Var = (z81) r81Var.e.get(i);
        if (view instanceof hra) {
            int i2 = g91.H;
            g91Var.c(z81Var, (b91) r81Var, ye9Var);
            return;
        }
        v81 v81Var = g91Var.G;
        if (v81Var != null) {
            v81Var.k(z81Var.c, z81Var.d, false);
        }
    }
}

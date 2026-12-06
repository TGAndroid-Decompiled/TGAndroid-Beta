package defpackage;

import android.view.View;
public final class k81 implements qd9 {
    public final ce9 a;
    public final l81 b;

    public k81(l81 l81Var, ce9 ce9Var) {
        this.b = l81Var;
        this.a = ce9Var;
    }

    @Override
    public final void d(int i, View view) {
        a91 a91Var = this.b.f;
        ce9 ce9Var = this.a;
        m81 m81Var = (m81) ce9Var.getAdapter();
        t81 t81Var = (t81) m81Var.e.get(i);
        if (view instanceof sqa) {
            int i2 = a91.H;
            a91Var.c(t81Var, (v81) m81Var, ce9Var);
            return;
        }
        p81 p81Var = a91Var.G;
        if (p81Var != null) {
            p81Var.g(t81Var.c, t81Var.d, false);
        }
    }
}

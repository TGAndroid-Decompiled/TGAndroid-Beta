package defpackage;

import android.view.View;
public final class ea1 implements co9 {
    public final oo9 a;
    public final fa1 b;

    public ea1(fa1 fa1Var, oo9 oo9Var) {
        this.b = fa1Var;
        this.a = oo9Var;
    }

    @Override
    public final void e(int i, View view) {
        ua1 ua1Var = this.b.f;
        oo9 oo9Var = this.a;
        ga1 ga1Var = (ga1) oo9Var.getAdapter();
        na1 na1Var = (na1) ga1Var.e.get(i);
        if (view instanceof v1b) {
            int i2 = ua1.K;
            ua1Var.c(na1Var, (pa1) ga1Var, oo9Var);
            return;
        }
        ja1 ja1Var = ua1Var.J;
        if (ja1Var != null) {
            ja1Var.f(na1Var.c, na1Var.d, false);
        }
    }
}

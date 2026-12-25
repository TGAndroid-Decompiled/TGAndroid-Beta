package defpackage;

import android.view.View;
public final class ia1 implements in9 {
    public final un9 a;
    public final ja1 b;

    public ia1(ja1 ja1Var, un9 un9Var) {
        this.b = ja1Var;
        this.a = un9Var;
    }

    @Override
    public final void d(int i, View view) {
        ya1 ya1Var = this.b.f;
        un9 un9Var = this.a;
        ka1 ka1Var = (ka1) un9Var.getAdapter();
        ra1 ra1Var = (ra1) ka1Var.e.get(i);
        if (view instanceof d1b) {
            int i2 = ya1.K;
            ya1Var.c(ra1Var, (ta1) ka1Var, un9Var);
            return;
        }
        na1 na1Var = ya1Var.J;
        if (na1Var != null) {
            na1Var.h(ra1Var.c, ra1Var.d, false);
        }
    }
}

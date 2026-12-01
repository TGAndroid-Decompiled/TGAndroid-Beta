package defpackage;

import android.view.View;
public final class s71 implements eb9 {
    public final qb9 a;
    public final t71 b;

    public s71(t71 t71Var, qb9 qb9Var) {
        this.b = t71Var;
        this.a = qb9Var;
    }

    @Override
    public final void c(int i, View view) {
        i81 i81Var = this.b.f;
        qb9 qb9Var = this.a;
        u71 u71Var = (u71) qb9Var.getAdapter();
        b81 b81Var = (b81) u71Var.e.get(i);
        if (view instanceof foa) {
            int i2 = i81.H;
            i81Var.c(b81Var, (d81) u71Var, qb9Var);
            return;
        }
        x71 x71Var = i81Var.G;
        if (x71Var != null) {
            x71Var.m(b81Var.c, b81Var.d, false);
        }
    }
}

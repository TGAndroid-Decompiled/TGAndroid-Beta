package defpackage;

import android.view.View;
public final class e81 implements zb9 {
    public final lc9 a;
    public final f81 b;

    public e81(f81 f81Var, lc9 lc9Var) {
        this.b = f81Var;
        this.a = lc9Var;
    }

    @Override
    public final void c(int i, View view) {
        u81 u81Var = this.b.f;
        lc9 lc9Var = this.a;
        g81 g81Var = (g81) lc9Var.getAdapter();
        n81 n81Var = (n81) g81Var.e.get(i);
        if (view instanceof xoa) {
            int i2 = u81.H;
            u81Var.c(n81Var, (p81) g81Var, lc9Var);
            return;
        }
        j81 j81Var = u81Var.G;
        if (j81Var != null) {
            j81Var.h(n81Var.c, n81Var.d, false);
        }
    }
}

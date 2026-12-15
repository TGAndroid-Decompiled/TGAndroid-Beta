package defpackage;

import android.view.View;
public final class s81 implements of9 {
    public final ag9 a;
    public final t81 b;

    public s81(t81 t81Var, ag9 ag9Var) {
        this.b = t81Var;
        this.a = ag9Var;
    }

    @Override
    public final void c(int i, View view) {
        j91 j91Var = this.b.f;
        ag9 ag9Var = this.a;
        u81 u81Var = (u81) ag9Var.getAdapter();
        c91 c91Var = (c91) u81Var.e.get(i);
        if (view instanceof qsa) {
            int i2 = j91.H;
            j91Var.c(c91Var, (e91) u81Var, ag9Var);
            return;
        }
        y81 y81Var = j91Var.G;
        if (y81Var != null) {
            y81Var.c(c91Var.c, c91Var.d, false);
        }
    }
}

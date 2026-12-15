package defpackage;

import android.view.View;
public final class s81 implements sf9 {
    public final eg9 a;
    public final t81 b;

    public s81(t81 t81Var, eg9 eg9Var) {
        this.b = t81Var;
        this.a = eg9Var;
    }

    @Override
    public final void c(int i, View view) {
        j91 j91Var = this.b.f;
        eg9 eg9Var = this.a;
        u81 u81Var = (u81) eg9Var.getAdapter();
        c91 c91Var = (c91) u81Var.e.get(i);
        if (view instanceof usa) {
            int i2 = j91.H;
            j91Var.c(c91Var, (e91) u81Var, eg9Var);
            return;
        }
        y81 y81Var = j91Var.G;
        if (y81Var != null) {
            y81Var.c(c91Var.c, c91Var.d, false);
        }
    }
}

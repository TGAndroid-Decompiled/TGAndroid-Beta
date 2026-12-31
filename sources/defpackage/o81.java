package defpackage;

import android.view.View;
public final class o81 implements fb9 {
    public final rb9 a;
    public final p81 b;

    public o81(p81 p81Var, rb9 rb9Var) {
        this.b = p81Var;
        this.a = rb9Var;
    }

    @Override
    public final void f(int i, View view) {
        e91 e91Var = this.b.f;
        rb9 rb9Var = this.a;
        q81 q81Var = (q81) rb9Var.getAdapter();
        x81 x81Var = (x81) q81Var.e.get(i);
        if (view instanceof wla) {
            int i2 = e91.K;
            e91Var.c(x81Var, (z81) q81Var, rb9Var);
            return;
        }
        t81 t81Var = e91Var.J;
        if (t81Var != null) {
            t81Var.l(x81Var.c, x81Var.d, false);
        }
    }
}

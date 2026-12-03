package defpackage;

import android.view.View;
public final class f81 implements ac9 {
    public final mc9 a;
    public final g81 b;

    public f81(g81 g81Var, mc9 mc9Var) {
        this.b = g81Var;
        this.a = mc9Var;
    }

    @Override
    public final void c(int i, View view) {
        v81 v81Var = this.b.f;
        mc9 mc9Var = this.a;
        h81 h81Var = (h81) mc9Var.getAdapter();
        o81 o81Var = (o81) h81Var.e.get(i);
        if (view instanceof yoa) {
            int i2 = v81.H;
            v81Var.c(o81Var, (q81) h81Var, mc9Var);
            return;
        }
        k81 k81Var = v81Var.G;
        if (k81Var != null) {
            k81Var.h(o81Var.c, o81Var.d, false);
        }
    }
}

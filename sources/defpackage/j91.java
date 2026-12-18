package defpackage;

import android.view.View;
public final class j91 implements pm9 {
    public final bn9 a;
    public final k91 b;

    public j91(k91 k91Var, bn9 bn9Var) {
        this.b = k91Var;
        this.a = bn9Var;
    }

    @Override
    public final void d(int i, View view) {
        aa1 aa1Var = this.b.f;
        bn9 bn9Var = this.a;
        l91 l91Var = (l91) bn9Var.getAdapter();
        t91 t91Var = (t91) l91Var.e.get(i);
        if (view instanceof p0b) {
            int i2 = aa1.K;
            aa1Var.c(t91Var, (v91) l91Var, bn9Var);
            return;
        }
        p91 p91Var = aa1Var.J;
        if (p91Var != null) {
            p91Var.e(t91Var.c, t91Var.d, false);
        }
    }
}

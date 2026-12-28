package defpackage;

import android.view.View;
public final class ps7 implements oe9, c08 {
    public final st7 a;

    public ps7(st7 st7Var) {
        this.a = st7Var;
    }

    @Override
    public final void c() {
        this.a.m2();
    }

    @Override
    public final g0g q1(View view, g0g g0gVar) {
        dx5 J0 = nm.J0(g0gVar, false);
        int i = J0.d;
        st7 st7Var = this.a;
        st7Var.K = i;
        st7Var.T = g0gVar.a.f(8).d;
        view.setPadding(J0.a, view.getPaddingTop(), J0.c, 0);
        st7Var.h2(false);
        view.post(new ss7(st7Var, (byte) 2));
        return g0g.b;
    }
}

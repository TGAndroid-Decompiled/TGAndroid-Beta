package defpackage;

import android.view.View;
public final class ut7 implements gg9, t18 {
    public final xu7 a;

    public ut7(xu7 xu7Var) {
        this.a = xu7Var;
    }

    @Override
    public final void c() {
        this.a.m2();
    }

    @Override
    public final b4g w1(View view, b4g b4gVar) {
        ex5 J0 = nm.J0(b4gVar, false);
        int i = J0.d;
        xu7 xu7Var = this.a;
        xu7Var.K = i;
        xu7Var.T = b4gVar.a.f(8).d;
        view.setPadding(J0.a, view.getPaddingTop(), J0.c, 0);
        xu7Var.h2(false);
        view.post(new xt7(xu7Var, (byte) 2));
        return b4g.b;
    }
}

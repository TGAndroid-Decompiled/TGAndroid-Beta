package defpackage;

import android.view.View;
public final class js7 implements hf9, wz7 {
    public final nt7 a;

    public js7(nt7 nt7Var) {
        this.a = nt7Var;
    }

    @Override
    public final void e() {
        this.a.f2();
    }

    @Override
    public final pdd r1(View view, pdd pddVar) {
        vw5 I0 = bm.I0(pddVar, false);
        int i = I0.d;
        nt7 nt7Var = this.a;
        nt7Var.H = i;
        nt7Var.Q = pddVar.a.f(8).d;
        view.setPadding(I0.a, view.getPaddingTop(), I0.c, 0);
        nt7Var.a2(false);
        view.post(new ms7(nt7Var, (byte) 2));
        return pdd.b;
    }
}

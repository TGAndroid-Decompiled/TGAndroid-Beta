package defpackage;

import android.view.View;
public final class op7 implements va9, lx7 {
    public final rq7 a;

    public op7(rq7 rq7Var) {
        this.a = rq7Var;
    }

    @Override
    public final qbg V0(View view, qbg qbgVar) {
        ut5 J0 = pm.J0(qbgVar, false);
        int i = J0.d;
        rq7 rq7Var = this.a;
        rq7Var.K = i;
        rq7Var.T = qbgVar.a.f(8).d;
        view.setPadding(J0.a, view.getPaddingTop(), J0.c, 0);
        rq7Var.h2(false);
        view.post(new rp7(rq7Var, (byte) 2));
        return qbg.b;
    }

    @Override
    public final void b() {
        this.a.m2();
    }
}

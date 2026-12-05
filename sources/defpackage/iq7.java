package defpackage;

import android.view.View;
public final class iq7 implements xc9, ux7 {
    public final lr7 a;

    public iq7(lr7 lr7Var) {
        this.a = lr7Var;
    }

    @Override
    public final tad A0(View view, tad tadVar) {
        nu5 I0 = pl.I0(tadVar, false);
        int i = I0.d;
        lr7 lr7Var = this.a;
        lr7Var.H = i;
        lr7Var.Q = tadVar.a.f(8).d;
        view.setPadding(I0.a, view.getPaddingTop(), I0.c, 0);
        lr7Var.U1(false);
        view.post(new lq7(lr7Var, (byte) 2));
        return tad.b;
    }

    @Override
    public final void e() {
        this.a.Z1();
    }
}

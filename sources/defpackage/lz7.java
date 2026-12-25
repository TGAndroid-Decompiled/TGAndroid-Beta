package defpackage;

import android.view.View;
public final class lz7 implements ym9, a78 {
    public final o08 a;

    public lz7(o08 o08Var) {
        this.a = o08Var;
    }

    @Override
    public final void e() {
        this.a.m2();
    }

    @Override
    public final ipd z1(View view, ipd ipdVar) {
        x26 J0 = cn.J0(ipdVar, false);
        int i = J0.d;
        o08 o08Var = this.a;
        o08Var.K = i;
        o08Var.T = ipdVar.a.f(8).d;
        view.setPadding(J0.a, view.getPaddingTop(), J0.c, 0);
        o08Var.h2(false);
        view.post(new oz7(o08Var, (byte) 2));
        return ipd.b;
    }
}

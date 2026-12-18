package defpackage;

import android.view.View;
public final class ny7 implements em9, i68 {
    public final pz7 a;

    public ny7(pz7 pz7Var) {
        this.a = pz7Var;
    }

    @Override
    public final cod J0(View view, cod codVar) {
        u16 I0 = cm.I0(codVar, false);
        int i = I0.d;
        pz7 pz7Var = this.a;
        pz7Var.K = i;
        pz7Var.T = codVar.a.f(8).d;
        view.setPadding(I0.a, view.getPaddingTop(), I0.c, 0);
        pz7Var.h2(false);
        view.post(new qy7(pz7Var, (byte) 2));
        return cod.b;
    }

    @Override
    public final void e() {
        this.a.m2();
    }
}

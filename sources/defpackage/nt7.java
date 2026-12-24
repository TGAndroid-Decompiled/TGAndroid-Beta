package defpackage;

import android.view.View;
public final class nt7 implements eh9, l18 {
    public final su7 a;

    public nt7(su7 su7Var) {
        this.a = su7Var;
    }

    @Override
    public final bhd N1(View view, bhd bhdVar) {
        hx5 J0 = bm.J0(bhdVar, false);
        int i = J0.d;
        su7 su7Var = this.a;
        su7Var.H = i;
        su7Var.Q = bhdVar.a.f(8).d;
        view.setPadding(J0.a, view.getPaddingTop(), J0.c, 0);
        su7Var.a2(false);
        view.post(new qt7(su7Var, (byte) 2));
        return bhd.b;
    }

    @Override
    public final void d() {
        this.a.f2();
    }
}

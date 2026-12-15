package defpackage;

import android.view.View;
public final class fs7 implements df9, sz7 {
    public final jt7 a;

    public fs7(jt7 jt7Var) {
        this.a = jt7Var;
    }

    @Override
    public final void e() {
        this.a.f2();
    }

    @Override
    public final edd r1(View view, edd eddVar) {
        sw5 I0 = bm.I0(eddVar, false);
        int i = I0.d;
        jt7 jt7Var = this.a;
        jt7Var.H = i;
        jt7Var.Q = eddVar.a.f(8).d;
        view.setPadding(I0.a, view.getPaddingTop(), I0.c, 0);
        jt7Var.a2(false);
        view.post(new is7(jt7Var, (byte) 2));
        return edd.b;
    }
}

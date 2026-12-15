package defpackage;

import android.view.View;
public final class ls7 implements jf9, yz7 {
    public final pt7 a;

    public ls7(pt7 pt7Var) {
        this.a = pt7Var;
    }

    @Override
    public final void e() {
        this.a.f2();
    }

    @Override
    public final rdd r1(View view, rdd rddVar) {
        xw5 I0 = bm.I0(rddVar, false);
        int i = I0.d;
        pt7 pt7Var = this.a;
        pt7Var.H = i;
        pt7Var.Q = rddVar.a.f(8).d;
        view.setPadding(I0.a, view.getPaddingTop(), I0.c, 0);
        pt7Var.a2(false);
        view.post(new os7(pt7Var, (byte) 2));
        return rdd.b;
    }
}

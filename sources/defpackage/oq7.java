package defpackage;

import android.view.View;
public final class oq7 implements fd9, by7 {
    public final rr7 a;

    public oq7(rr7 rr7Var) {
        this.a = rr7Var;
    }

    @Override
    public final void e() {
        this.a.b2();
    }

    @Override
    public final zad w0(View view, zad zadVar) {
        uu5 I0 = ul.I0(zadVar, false);
        int i = I0.d;
        rr7 rr7Var = this.a;
        rr7Var.H = i;
        rr7Var.Q = zadVar.a.f(8).d;
        view.setPadding(I0.a, view.getPaddingTop(), I0.c, 0);
        rr7Var.W1(false);
        view.post(new rq7(rr7Var, (byte) 2));
        return zad.b;
    }
}

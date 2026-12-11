package defpackage;

import android.view.View;
public final class jr7 implements be9, ty7 {
    public final ms7 a;

    public jr7(ms7 ms7Var) {
        this.a = ms7Var;
    }

    @Override
    public final kbd F0(View view, kbd kbdVar) {
        xv5 I0 = am.I0(kbdVar, false);
        int i = I0.d;
        ms7 ms7Var = this.a;
        ms7Var.H = i;
        ms7Var.Q = kbdVar.a.f(8).d;
        view.setPadding(I0.a, view.getPaddingTop(), I0.c, 0);
        ms7Var.b2(false);
        view.post(new mr7(ms7Var, (byte) 2));
        return kbd.b;
    }

    @Override
    public final void e() {
        this.a.g2();
    }
}

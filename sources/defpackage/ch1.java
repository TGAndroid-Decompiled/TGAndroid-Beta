package defpackage;

import android.view.View;
public final class ch1 extends y5f {
    public k97 a;
    public int b = 0;
    public boolean c = true;
    public int d = 0;
    public int e;
    public final dh1 f;

    public ch1(dh1 dh1Var) {
        this.f = dh1Var;
    }

    @Override
    public final void a() {
        k97 k97Var = this.a;
        dh1 dh1Var = this.f;
        if (k97Var != null) {
            int indexOf = dh1Var.q0.indexOf(k97Var) + dh1Var.F.f;
            if (indexOf >= 0) {
                dh1Var.y.h1(indexOf, this.e, false);
            }
        } else {
            dh1Var.y.h1(this.b, this.d, this.c);
        }
        this.a = null;
        dh1Var.W = true;
        dh1Var.i1();
        ul.e3(new ys0(this, (byte) 27));
    }

    @Override
    public final void c() {
        dh1 dh1Var = this.f;
        dh1Var.L0 = dh1Var.getNotificationCenter().p(dh1.S0, dh1Var.L0, true);
    }

    @Override
    public final void d(View view) {
        if (view instanceof qd2) {
            this.f.h.add((qd2) view);
        }
    }
}

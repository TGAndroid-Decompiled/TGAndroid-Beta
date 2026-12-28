package defpackage;

import android.view.View;
public final class ih1 extends awh {
    public xa7 a;
    public int b = 0;
    public boolean c = true;
    public int d = 0;
    public int e;
    public final jh1 f;

    public ih1(jh1 jh1Var) {
        this.f = jh1Var;
    }

    @Override
    public final void a() {
        xa7 xa7Var = this.a;
        jh1 jh1Var = this.f;
        if (xa7Var != null) {
            int indexOf = jh1Var.t0.indexOf(xa7Var) + jh1Var.I.f;
            if (indexOf >= 0) {
                jh1Var.y.h1(indexOf, this.e, false);
            }
        } else {
            jh1Var.y.h1(this.b, this.d, this.c);
        }
        this.a = null;
        jh1Var.Z = true;
        jh1Var.q1();
        nm.h3(new nt0(this, (byte) 28));
    }

    @Override
    public final void c() {
        jh1 jh1Var = this.f;
        jh1Var.O0 = jh1Var.getNotificationCenter().p(jh1.V0, jh1Var.O0, true);
    }

    @Override
    public final void d(View view) {
        if (view instanceof od2) {
            this.f.h.add((od2) view);
        }
    }
}

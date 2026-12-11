package defpackage;

import android.view.View;
public final class eh1 extends k6f {
    public ca7 a;
    public int b = 0;
    public boolean c = true;
    public int d = 0;
    public int e;
    public final fh1 f;

    public eh1(fh1 fh1Var) {
        this.f = fh1Var;
    }

    @Override
    public final void a() {
        ca7 ca7Var = this.a;
        fh1 fh1Var = this.f;
        if (ca7Var != null) {
            int indexOf = fh1Var.q0.indexOf(ca7Var) + fh1Var.F.f;
            if (indexOf >= 0) {
                fh1Var.y.h1(indexOf, this.e, false);
            }
        } else {
            fh1Var.y.h1(this.b, this.d, this.c);
        }
        this.a = null;
        fh1Var.W = true;
        fh1Var.j1();
        am.f3(new ct0(this, (byte) 27));
    }

    @Override
    public final void c() {
        fh1 fh1Var = this.f;
        fh1Var.L0 = fh1Var.getNotificationCenter().p(fh1.S0, fh1Var.L0, true);
    }

    @Override
    public final void d(View view) {
        if (view instanceof td2) {
            this.f.h.add((td2) view);
        }
    }
}

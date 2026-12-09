package defpackage;

import android.view.View;
public final class gh1 extends t6f {
    public pa7 a;
    public int b = 0;
    public boolean c = true;
    public int d = 0;
    public int e;
    public final hh1 f;

    public gh1(hh1 hh1Var) {
        this.f = hh1Var;
    }

    @Override
    public final void a() {
        pa7 pa7Var = this.a;
        hh1 hh1Var = this.f;
        if (pa7Var != null) {
            int indexOf = hh1Var.q0.indexOf(pa7Var) + hh1Var.F.f;
            if (indexOf >= 0) {
                hh1Var.y.h1(indexOf, this.e, false);
            }
        } else {
            hh1Var.y.h1(this.b, this.d, this.c);
        }
        this.a = null;
        hh1Var.W = true;
        hh1Var.i1();
        bm.f3(new ct0(this, (byte) 29));
    }

    @Override
    public final void c() {
        hh1 hh1Var = this.f;
        hh1Var.L0 = hh1Var.getNotificationCenter().p(hh1.S0, hh1Var.L0, true);
    }

    @Override
    public final void d(View view) {
        if (view instanceof vd2) {
            this.f.h.add((vd2) view);
        }
    }
}

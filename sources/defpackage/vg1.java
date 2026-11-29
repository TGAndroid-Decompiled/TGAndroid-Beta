package defpackage;

import android.view.View;
public final class vg1 extends m0f {
    public s67 a;
    public int b = 0;
    public boolean c = true;
    public int d = 0;
    public int e;
    public final wg1 f;

    public vg1(wg1 wg1Var) {
        this.f = wg1Var;
    }

    @Override
    public final void a() {
        s67 s67Var = this.a;
        wg1 wg1Var = this.f;
        if (s67Var != null) {
            int indexOf = wg1Var.q0.indexOf(s67Var) + wg1Var.F.f;
            if (indexOf >= 0) {
                wg1Var.y.h1(indexOf, this.e, false);
            }
        } else {
            wg1Var.y.h1(this.b, this.d, this.c);
        }
        this.a = null;
        wg1Var.W = true;
        wg1Var.i1();
        hm.c3(new vs0(this, (byte) 27));
    }

    @Override
    public final void c() {
        wg1 wg1Var = this.f;
        wg1Var.L0 = wg1Var.getNotificationCenter().p(wg1.S0, wg1Var.L0, true);
    }

    @Override
    public final void d(View view) {
        if (view instanceof bd2) {
            this.f.h.add((bd2) view);
        }
    }
}

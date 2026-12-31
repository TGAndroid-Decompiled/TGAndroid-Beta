package defpackage;

import android.view.View;
public final class ug1 extends s7i {
    public z77 a;
    public int b = 0;
    public boolean c = true;
    public int d = 0;
    public int e;
    public final vg1 f;

    public ug1(vg1 vg1Var) {
        this.f = vg1Var;
    }

    @Override
    public final void a() {
        z77 z77Var = this.a;
        vg1 vg1Var = this.f;
        if (z77Var != null) {
            int indexOf = vg1Var.t0.indexOf(z77Var) + vg1Var.I.f;
            if (indexOf >= 0) {
                vg1Var.y.h1(indexOf, this.e, false);
            }
        } else {
            vg1Var.y.h1(this.b, this.d, this.c);
        }
        this.a = null;
        vg1Var.Z = true;
        vg1Var.q1();
        pm.h3(new ct0(this, (byte) 28));
    }

    @Override
    public final void c() {
        vg1 vg1Var = this.f;
        vg1Var.O0 = vg1Var.getNotificationCenter().p(vg1.V0, vg1Var.O0, true);
    }

    @Override
    public final void d(View view) {
        if (view instanceof hc2) {
            this.f.h.add((hc2) view);
        }
    }
}

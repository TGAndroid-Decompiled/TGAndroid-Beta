package defpackage;

import android.view.View;
public final class uv extends j31 {
    public final byte d = 0;
    public final Object e;
    public final Object f;
    public final Object g;

    public uv(gx1 gx1Var, qh7 qh7Var, dg2 dg2Var) {
        this.g = gx1Var;
        this.e = qh7Var;
        this.f = dg2Var;
    }

    @Override
    public final void b() {
        switch (this.d) {
            case 0:
                ev5 ev5Var = (ev5) this.e;
                ev5Var.c.m(ev5Var.w, true);
                View view = ev5Var.s;
                if (view != null) {
                    view.invalidate();
                }
                c(false);
                return;
            default:
                super.b();
                return;
        }
    }

    @Override
    public final void c(boolean z) {
        switch (this.d) {
            case 1:
                if (!z) {
                    cn.h3(new zr1(((gx1) this.g).a, (byte) 9), 250L);
                    return;
                }
                return;
            default:
                super.c(z);
                return;
        }
    }

    @Override
    public final void d() {
        View view;
        byte b = this.d;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                uj6 uj6Var = (uj6) obj3;
                ev5 ev5Var = (ev5) obj2;
                ev5Var.getClass();
                qj6 qj6Var = ev5Var.c;
                ay ayVar = (ay) obj;
                if (ayVar != null) {
                    view = ayVar.b;
                } else {
                    view = null;
                }
                ev5Var.s = view;
                t4c t4cVar = (t4c) uj6Var.i;
                qj6Var.m(ev5Var.w, true);
                if (ayVar != null) {
                    ev5Var.w = qj6.j(ayVar.d, uj6Var.i, 0.0f);
                    int v0 = d7c.v0(null, d7c.we, false);
                    ev5Var.w.h(d7c.q1(0.8f, v0), d7c.q1(1.3f, v0), d7c.q1(1.0f, v0), d7c.q1(4.0f, v0));
                    ev5Var.w.x.setStrokeWidth(cn.O(1.25f));
                    qj6Var.b(ev5Var.w, ayVar);
                }
                View view2 = ev5Var.s;
                if (view2 != null) {
                    view2.invalidate();
                }
                super.d();
                return;
            default:
                wx1 wx1Var = ((gx1) obj3).a;
                wx1Var.Fc = ((qh7) obj2).i1();
                wx1Var.Gc = 0;
                wx1Var.Hc = null;
                ((dg2) obj).invalidate();
                return;
        }
    }

    public uv(ev5 ev5Var, ay ayVar, uj6 uj6Var) {
        this.e = ev5Var;
        this.f = ayVar;
        this.g = uj6Var;
    }
}

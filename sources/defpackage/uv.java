package defpackage;

import android.view.View;
public final class uv extends l31 {
    public final byte d = 0;
    public final Object e;
    public final Object f;
    public final Object g;

    public uv(ix1 ix1Var, fi7 fi7Var, eg2 eg2Var) {
        this.g = ix1Var;
        this.e = fi7Var;
        this.f = eg2Var;
    }

    @Override
    public final void b() {
        switch (this.d) {
            case 0:
                iv5 iv5Var = (iv5) this.e;
                iv5Var.c.m(iv5Var.w, true);
                View view = iv5Var.s;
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
                    cn.h3(new bs1(((ix1) this.g).a, (byte) 9), 250L);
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
                wj6 wj6Var = (wj6) obj3;
                iv5 iv5Var = (iv5) obj2;
                iv5Var.getClass();
                sj6 sj6Var = iv5Var.c;
                ay ayVar = (ay) obj;
                if (ayVar != null) {
                    view = ayVar.b;
                } else {
                    view = null;
                }
                iv5Var.s = view;
                a6c a6cVar = (a6c) wj6Var.i;
                sj6Var.m(iv5Var.w, true);
                if (ayVar != null) {
                    iv5Var.w = sj6.j(ayVar.d, wj6Var.i, 0.0f);
                    int v0 = l8c.v0(null, l8c.we, false);
                    iv5Var.w.h(l8c.q1(0.8f, v0), l8c.q1(1.3f, v0), l8c.q1(1.0f, v0), l8c.q1(4.0f, v0));
                    iv5Var.w.x.setStrokeWidth(cn.O(1.25f));
                    sj6Var.b(iv5Var.w, ayVar);
                }
                View view2 = iv5Var.s;
                if (view2 != null) {
                    view2.invalidate();
                }
                super.d();
                return;
            default:
                yx1 yx1Var = ((ix1) obj3).a;
                yx1Var.Fc = ((fi7) obj2).i1();
                yx1Var.Gc = 0;
                yx1Var.Hc = null;
                ((eg2) obj).invalidate();
                return;
        }
    }

    public uv(iv5 iv5Var, ay ayVar, wj6 wj6Var) {
        this.e = iv5Var;
        this.f = ayVar;
        this.g = wj6Var;
    }
}

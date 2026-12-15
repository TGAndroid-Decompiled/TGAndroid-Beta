package defpackage;

import android.view.View;
public final class su extends u11 {
    public final byte d = 0;
    public final Object e;
    public final Object f;
    public final Object g;

    public su(qv1 qv1Var, bb7 bb7Var, yd2 yd2Var) {
        this.g = qv1Var;
        this.e = bb7Var;
        this.f = yd2Var;
    }

    @Override
    public final void b() {
        switch (this.d) {
            case 0:
                hp5 hp5Var = (hp5) this.e;
                hp5Var.c.m(hp5Var.w, true);
                View view = hp5Var.s;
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
                    bm.g3(new iq1(((qv1) this.g).a, (byte) 8), 250L);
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
                hd6 hd6Var = (hd6) obj3;
                hp5 hp5Var = (hp5) obj2;
                hp5Var.getClass();
                dd6 dd6Var = hp5Var.c;
                yw ywVar = (yw) obj;
                if (ywVar != null) {
                    view = ywVar.b;
                } else {
                    view = null;
                }
                hp5Var.s = view;
                vvb vvbVar = (vvb) hd6Var.i;
                dd6Var.m(hp5Var.w, true);
                if (ywVar != null) {
                    hp5Var.w = dd6.j(ywVar.d, hd6Var.i, 0.0f);
                    int v0 = eyb.v0(null, eyb.we, false);
                    hp5Var.w.h(eyb.p1(0.8f, v0), eyb.p1(1.3f, v0), eyb.p1(1.0f, v0), eyb.p1(4.0f, v0));
                    hp5Var.w.x.setStrokeWidth(bm.O(1.25f));
                    dd6Var.b(hp5Var.w, ywVar);
                }
                View view2 = hp5Var.s;
                if (view2 != null) {
                    view2.invalidate();
                }
                super.d();
                return;
            default:
                gw1 gw1Var = ((qv1) obj3).a;
                gw1Var.xc = ((bb7) obj2).f1();
                gw1Var.yc = 0;
                gw1Var.zc = null;
                ((yd2) obj).invalidate();
                return;
        }
    }

    public su(hp5 hp5Var, yw ywVar, hd6 hd6Var) {
        this.e = hp5Var;
        this.f = ywVar;
        this.g = hd6Var;
    }
}

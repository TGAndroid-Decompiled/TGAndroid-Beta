package defpackage;

import android.view.View;
public final class su extends u11 {
    public final byte d = 0;
    public final Object e;
    public final Object f;
    public final Object g;

    public su(qv1 qv1Var, db7 db7Var, yd2 yd2Var) {
        this.g = qv1Var;
        this.e = db7Var;
        this.f = yd2Var;
    }

    @Override
    public final void b() {
        switch (this.d) {
            case 0:
                jp5 jp5Var = (jp5) this.e;
                jp5Var.c.m(jp5Var.w, true);
                View view = jp5Var.s;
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
                jd6 jd6Var = (jd6) obj3;
                jp5 jp5Var = (jp5) obj2;
                jp5Var.getClass();
                fd6 fd6Var = jp5Var.c;
                yw ywVar = (yw) obj;
                if (ywVar != null) {
                    view = ywVar.b;
                } else {
                    view = null;
                }
                jp5Var.s = view;
                xvb xvbVar = (xvb) jd6Var.i;
                fd6Var.m(jp5Var.w, true);
                if (ywVar != null) {
                    jp5Var.w = fd6.j(ywVar.d, jd6Var.i, 0.0f);
                    int v0 = gyb.v0(null, gyb.we, false);
                    jp5Var.w.h(gyb.p1(0.8f, v0), gyb.p1(1.3f, v0), gyb.p1(1.0f, v0), gyb.p1(4.0f, v0));
                    jp5Var.w.x.setStrokeWidth(bm.O(1.25f));
                    fd6Var.b(jp5Var.w, ywVar);
                }
                View view2 = jp5Var.s;
                if (view2 != null) {
                    view2.invalidate();
                }
                super.d();
                return;
            default:
                gw1 gw1Var = ((qv1) obj3).a;
                gw1Var.xc = ((db7) obj2).f1();
                gw1Var.yc = 0;
                gw1Var.zc = null;
                ((yd2) obj).invalidate();
                return;
        }
    }

    public su(jp5 jp5Var, yw ywVar, jd6 jd6Var) {
        this.e = jp5Var;
        this.f = ywVar;
        this.g = jd6Var;
    }
}

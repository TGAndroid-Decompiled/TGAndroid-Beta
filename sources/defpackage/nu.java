package defpackage;

import android.view.View;
public final class nu extends p11 {
    public final byte d = 0;
    public final Object e;
    public final Object f;
    public final Object g;

    public nu(qv1 qv1Var, k97 k97Var, qd2 qd2Var) {
        this.g = qv1Var;
        this.e = k97Var;
        this.f = qd2Var;
    }

    @Override
    public final void b() {
        switch (this.d) {
            case 0:
                gn5 gn5Var = (gn5) this.e;
                gn5Var.c.m(gn5Var.w, true);
                View view = gn5Var.s;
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
                    ul.f3(new hq1(((qv1) this.g).a, (byte) 8), 250L);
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
                eb6 eb6Var = (eb6) obj3;
                gn5 gn5Var = (gn5) obj2;
                gn5Var.getClass();
                ab6 ab6Var = gn5Var.c;
                tw twVar = (tw) obj;
                if (twVar != null) {
                    view = twVar.b;
                } else {
                    view = null;
                }
                gn5Var.s = view;
                htb htbVar = (htb) eb6Var.i;
                ab6Var.m(gn5Var.w, true);
                if (twVar != null) {
                    gn5Var.w = ab6.j(twVar.d, eb6Var.i, 0.0f);
                    int x0 = svb.x0(null, svb.Ce, false);
                    gn5Var.w.g(svb.r1(0.8f, x0), svb.r1(1.3f, x0), svb.r1(1.0f, x0), svb.r1(4.0f, x0));
                    gn5Var.w.x.setStrokeWidth(ul.O(1.25f));
                    ab6Var.b(gn5Var.w, twVar);
                }
                View view2 = gn5Var.s;
                if (view2 != null) {
                    view2.invalidate();
                }
                super.d();
                return;
            default:
                gw1 gw1Var = ((qv1) obj3).a;
                gw1Var.uc = ((k97) obj2).f1();
                gw1Var.vc = 0;
                gw1Var.wc = null;
                ((qd2) obj).invalidate();
                return;
        }
    }

    public nu(gn5 gn5Var, tw twVar, eb6 eb6Var) {
        this.e = gn5Var;
        this.f = twVar;
        this.g = eb6Var;
    }
}

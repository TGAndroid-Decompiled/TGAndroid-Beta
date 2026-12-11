package defpackage;

import android.view.View;
public final class ru extends u11 {
    public final byte d = 0;
    public final Object e;
    public final Object f;
    public final Object g;

    public ru(rv1 rv1Var, ca7 ca7Var, td2 td2Var) {
        this.g = rv1Var;
        this.e = ca7Var;
        this.f = td2Var;
    }

    @Override
    public final void b() {
        switch (this.d) {
            case 0:
                jo5 jo5Var = (jo5) this.e;
                jo5Var.c.m(jo5Var.w, true);
                View view = jo5Var.s;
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
                    am.g3(new jq1(((rv1) this.g).a, (byte) 8), 250L);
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
                ic6 ic6Var = (ic6) obj3;
                jo5 jo5Var = (jo5) obj2;
                jo5Var.getClass();
                ec6 ec6Var = jo5Var.c;
                xw xwVar = (xw) obj;
                if (xwVar != null) {
                    view = xwVar.b;
                } else {
                    view = null;
                }
                jo5Var.s = view;
                ytb ytbVar = (ytb) ic6Var.i;
                ec6Var.m(jo5Var.w, true);
                if (xwVar != null) {
                    jo5Var.w = ec6.j(xwVar.d, ic6Var.i, 0.0f);
                    int x0 = jwb.x0(null, jwb.Ce, false);
                    jo5Var.w.g(jwb.r1(0.8f, x0), jwb.r1(1.3f, x0), jwb.r1(1.0f, x0), jwb.r1(4.0f, x0));
                    jo5Var.w.x.setStrokeWidth(am.O(1.25f));
                    ec6Var.b(jo5Var.w, xwVar);
                }
                View view2 = jo5Var.s;
                if (view2 != null) {
                    view2.invalidate();
                }
                super.d();
                return;
            default:
                hw1 hw1Var = ((rv1) obj3).a;
                hw1Var.yc = ((ca7) obj2).f1();
                hw1Var.zc = 0;
                hw1Var.Ac = null;
                ((td2) obj).invalidate();
                return;
        }
    }

    public ru(jo5 jo5Var, xw xwVar, ic6 ic6Var) {
        this.e = jo5Var;
        this.f = xwVar;
        this.g = ic6Var;
    }
}

package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class dt1 extends h9f {
    public final byte a;
    public final Object b;

    public dt1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(boolean z) {
        byte b = this.a;
        ca7 ca7Var = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                hw1 hw1Var = (hw1) obj;
                hw1Var.M9 = !z;
                if (z) {
                    if (hw1Var.x9 != null) {
                        hw1Var.Dc(0.0f);
                        hw1Var.x9 = null;
                    }
                    hw1Var.y9 = false;
                    hw1Var.E9 = false;
                    zt1 zt1Var = hw1Var.G9;
                    if (zt1Var != null) {
                        am.r(zt1Var.I);
                        zt1Var.a();
                    }
                }
                hw1Var.gd();
                return;
            case 1:
                ya7 ya7Var = (ya7) obj;
                sa7 sa7Var = ya7Var.e;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ya7Var.s;
                eb7 eb7Var = ya7Var.d0;
                if (eb7Var.s) {
                    if (!z) {
                        if (actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b > 0.0f) {
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
                            return;
                        }
                        return;
                    } else if (sa7Var.v - sa7Var.u > li7.s1(eb7Var.x).n4.X1.f()) {
                        ya7Var.f();
                        return;
                    } else {
                        sub subVar = sa7Var.W;
                        if (subVar != null) {
                            ca7Var = ((td2) subVar).getMessageObject();
                        }
                        ca7 a = ya7Var.a(ca7Var);
                        ga7 ga7Var = eb7Var.d;
                        if (ga7Var.d == null) {
                            int i = sa7Var.u;
                            ga7Var.e = i;
                            int i2 = sa7Var.v;
                            ga7Var.f = i2;
                            ga7Var.d = wv1.b(i, i2, a);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(ya7Var.J);
                            return;
                        }
                        return;
                    }
                }
                return;
            default:
                zd8 zd8Var = (zd8) obj;
                vd8 vd8Var = zd8Var.q1;
                boolean w = zd8Var.k0.W.w();
                ukb ukbVar = ((lkb) vd8Var).d;
                ukbVar.j1 = w;
                ukbVar.U();
                return;
        }
    }

    @Override
    public final void b() {
        a aVar;
        a aVar2;
        switch (this.a) {
            case 0:
                hw1 hw1Var = (hw1) this.b;
                aVar = ((e) hw1Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) hw1Var).actionBar;
                    if (aVar2.C()) {
                        hw1Var.M5(false);
                    }
                }
                hw1Var.j6();
                hw1Var.N3.j(58, 0L, null);
                return;
            default:
                return;
        }
    }
}

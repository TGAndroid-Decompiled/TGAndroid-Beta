package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class dt1 extends lbf {
    public final byte a;
    public final Object b;

    public dt1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(boolean z) {
        byte b = this.a;
        ab7 ab7Var = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                gw1 gw1Var = (gw1) obj;
                gw1Var.M9 = !z;
                if (z) {
                    if (gw1Var.x9 != null) {
                        gw1Var.Ac(0.0f);
                        gw1Var.x9 = null;
                    }
                    gw1Var.y9 = false;
                    gw1Var.E9 = false;
                    zt1 zt1Var = gw1Var.G9;
                    if (zt1Var != null) {
                        bm.r(zt1Var.I);
                        zt1Var.a();
                    }
                }
                gw1Var.ed();
                return;
            case 1:
                wb7 wb7Var = (wb7) obj;
                qb7 qb7Var = wb7Var.e;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = wb7Var.s;
                cc7 cc7Var = wb7Var.d0;
                if (cc7Var.s) {
                    if (!z) {
                        if (actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b > 0.0f) {
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
                            return;
                        }
                        return;
                    } else if (qb7Var.v - qb7Var.u > lj7.s1(cc7Var.x).n4.W1.f()) {
                        wb7Var.f();
                        return;
                    } else {
                        mwb mwbVar = qb7Var.W;
                        if (mwbVar != null) {
                            ab7Var = ((yd2) mwbVar).getMessageObject();
                        }
                        ab7 a = wb7Var.a(ab7Var);
                        eb7 eb7Var = cc7Var.d;
                        if (eb7Var.d == null) {
                            int i = qb7Var.u;
                            eb7Var.e = i;
                            int i2 = qb7Var.v;
                            eb7Var.f = i2;
                            eb7Var.d = vv1.b(i, i2, a);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(wb7Var.J);
                            return;
                        }
                        return;
                    }
                }
                return;
            default:
                ef8 ef8Var = (ef8) obj;
                af8 af8Var = ef8Var.r1;
                boolean w = ef8Var.l0.W.w();
                nmb nmbVar = ((emb) af8Var).d;
                nmbVar.j1 = w;
                nmbVar.U();
                return;
        }
    }

    @Override
    public final void b() {
        a aVar;
        a aVar2;
        switch (this.a) {
            case 0:
                gw1 gw1Var = (gw1) this.b;
                aVar = ((e) gw1Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) gw1Var).actionBar;
                    if (aVar2.C()) {
                        gw1Var.K5(false);
                    }
                }
                gw1Var.h6();
                gw1Var.N3.j(58, 0L, null);
                return;
            default:
                return;
        }
    }
}

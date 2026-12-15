package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class dt1 extends bbf {
    public final byte a;
    public final Object b;

    public dt1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(boolean z) {
        byte b = this.a;
        xa7 xa7Var = null;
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
                sb7 sb7Var = (sb7) obj;
                mb7 mb7Var = sb7Var.e;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = sb7Var.s;
                yb7 yb7Var = sb7Var.d0;
                if (yb7Var.s) {
                    if (!z) {
                        if (actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b > 0.0f) {
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
                            return;
                        }
                        return;
                    } else if (mb7Var.v - mb7Var.u > ij7.s1(yb7Var.x).n4.W1.f()) {
                        sb7Var.f();
                        return;
                    } else {
                        fwb fwbVar = mb7Var.W;
                        if (fwbVar != null) {
                            xa7Var = ((yd2) fwbVar).getMessageObject();
                        }
                        xa7 a = sb7Var.a(xa7Var);
                        bb7 bb7Var = yb7Var.d;
                        if (bb7Var.d == null) {
                            int i = mb7Var.u;
                            bb7Var.e = i;
                            int i2 = mb7Var.v;
                            bb7Var.f = i2;
                            bb7Var.d = vv1.b(i, i2, a);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(sb7Var.J);
                            return;
                        }
                        return;
                    }
                }
                return;
            default:
                bf8 bf8Var = (bf8) obj;
                xe8 xe8Var = bf8Var.r1;
                boolean w = bf8Var.l0.W.w();
                gmb gmbVar = ((xlb) xe8Var).d;
                gmbVar.j1 = w;
                gmbVar.U();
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

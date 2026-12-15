package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class dt1 extends pbf {
    public final byte a;
    public final Object b;

    public dt1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(boolean z) {
        byte b = this.a;
        db7 db7Var = null;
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
                zb7 zb7Var = (zb7) obj;
                tb7 tb7Var = zb7Var.e;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = zb7Var.s;
                fc7 fc7Var = zb7Var.d0;
                if (fc7Var.s) {
                    if (!z) {
                        if (actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b > 0.0f) {
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
                            return;
                        }
                        return;
                    } else if (tb7Var.v - tb7Var.u > oj7.s1(fc7Var.x).n4.W1.f()) {
                        zb7Var.f();
                        return;
                    } else {
                        qwb qwbVar = tb7Var.W;
                        if (qwbVar != null) {
                            db7Var = ((yd2) qwbVar).getMessageObject();
                        }
                        db7 a = zb7Var.a(db7Var);
                        hb7 hb7Var = fc7Var.d;
                        if (hb7Var.d == null) {
                            int i = tb7Var.u;
                            hb7Var.e = i;
                            int i2 = tb7Var.v;
                            hb7Var.f = i2;
                            hb7Var.d = vv1.b(i, i2, a);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(zb7Var.J);
                            return;
                        }
                        return;
                    }
                }
                return;
            default:
                hf8 hf8Var = (hf8) obj;
                df8 df8Var = hf8Var.r1;
                boolean w = hf8Var.l0.W.w();
                smb smbVar = ((jmb) df8Var).d;
                smbVar.j1 = w;
                smbVar.U();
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

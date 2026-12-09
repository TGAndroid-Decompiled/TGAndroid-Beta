package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ft1 extends q9f {
    public final byte a;
    public final Object b;

    public ft1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(boolean z) {
        byte b = this.a;
        pa7 pa7Var = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                kw1 kw1Var = (kw1) obj;
                kw1Var.M9 = !z;
                if (z) {
                    if (kw1Var.x9 != null) {
                        kw1Var.Cc(0.0f);
                        kw1Var.x9 = null;
                    }
                    kw1Var.y9 = false;
                    kw1Var.E9 = false;
                    cu1 cu1Var = kw1Var.G9;
                    if (cu1Var != null) {
                        bm.r(cu1Var.I);
                        cu1Var.a();
                    }
                }
                kw1Var.fd();
                return;
            case 1:
                lb7 lb7Var = (lb7) obj;
                fb7 fb7Var = lb7Var.e;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = lb7Var.s;
                rb7 rb7Var = lb7Var.d0;
                if (rb7Var.s) {
                    if (!z) {
                        if (actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b > 0.0f) {
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
                            return;
                        }
                        return;
                    } else if (fb7Var.v - fb7Var.u > xi7.s1(rb7Var.x).n4.Y1.f()) {
                        lb7Var.f();
                        return;
                    } else {
                        wub wubVar = fb7Var.W;
                        if (wubVar != null) {
                            pa7Var = ((vd2) wubVar).getMessageObject();
                        }
                        pa7 a = lb7Var.a(pa7Var);
                        ta7 ta7Var = rb7Var.d;
                        if (ta7Var.d == null) {
                            int i = fb7Var.u;
                            ta7Var.e = i;
                            int i2 = fb7Var.v;
                            ta7Var.f = i2;
                            ta7Var.d = zv1.b(i, i2, a);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(lb7Var.J);
                            return;
                        }
                        return;
                    }
                }
                return;
            default:
                ie8 ie8Var = (ie8) obj;
                ee8 ee8Var = ie8Var.q1;
                boolean w = ie8Var.k0.W.w();
                zkb zkbVar = ((qkb) ee8Var).d;
                zkbVar.j1 = w;
                zkbVar.U();
                return;
        }
    }

    @Override
    public final void b() {
        a aVar;
        a aVar2;
        switch (this.a) {
            case 0:
                kw1 kw1Var = (kw1) this.b;
                aVar = ((e) kw1Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) kw1Var).actionBar;
                    if (aVar2.C()) {
                        kw1Var.L5(false);
                    }
                }
                kw1Var.i6();
                kw1Var.N3.j(58, 0L, null);
                return;
            default:
                return;
        }
    }
}

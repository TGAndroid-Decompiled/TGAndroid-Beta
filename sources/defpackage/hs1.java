package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class hs1 extends v5f {
    public final byte a;
    public final Object b;

    public hs1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(boolean z) {
        byte b = this.a;
        a87 a87Var = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                ov1 ov1Var = (ov1) obj;
                ov1Var.M9 = !z;
                if (z) {
                    if (ov1Var.x9 != null) {
                        ov1Var.zc(0.0f);
                        ov1Var.x9 = null;
                    }
                    ov1Var.y9 = false;
                    ov1Var.E9 = false;
                    gt1 gt1Var = ov1Var.G9;
                    if (gt1Var != null) {
                        gl.r(gt1Var.I);
                        gt1Var.a();
                    }
                }
                ov1Var.bd();
                return;
            case 1:
                w87 w87Var = (w87) obj;
                q87 q87Var = w87Var.e;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = w87Var.s;
                c97 c97Var = w87Var.d0;
                if (c97Var.s) {
                    if (!z) {
                        if (actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b > 0.0f) {
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
                            return;
                        }
                        return;
                    } else if (q87Var.v - q87Var.u > fg7.s1(c97Var.x).l4.W1.f()) {
                        w87Var.f();
                        return;
                    } else {
                        lrb lrbVar = q87Var.W;
                        if (lrbVar != null) {
                            a87Var = ((yc2) lrbVar).getMessageObject();
                        }
                        a87 a = w87Var.a(a87Var);
                        e87 e87Var = c97Var.d;
                        if (e87Var.d == null) {
                            int i = q87Var.u;
                            e87Var.e = i;
                            int i2 = q87Var.v;
                            e87Var.f = i2;
                            e87Var.d = dv1.b(i, i2, a);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(w87Var.J);
                            return;
                        }
                        return;
                    }
                }
                return;
            default:
                xa8 xa8Var = (xa8) obj;
                sa8 sa8Var = xa8Var.G1;
                boolean w = xa8Var.A0.W.w();
                nhb nhbVar = ((ehb) sa8Var).d;
                nhbVar.j1 = w;
                nhbVar.U();
                return;
        }
    }

    @Override
    public final void b() {
        a aVar;
        a aVar2;
        switch (this.a) {
            case 0:
                ov1 ov1Var = (ov1) this.b;
                aVar = ((e) ov1Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) ov1Var).actionBar;
                    if (aVar2.C()) {
                        ov1Var.K5(false);
                    }
                }
                ov1Var.h6();
                ov1Var.N3.j(58, 0L, null);
                return;
            default:
                return;
        }
    }
}

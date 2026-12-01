package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class hs1 extends w5f {
    public final byte a;
    public final Object b;

    public hs1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(boolean z) {
        byte b = this.a;
        z77 z77Var = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                ov1 ov1Var = (ov1) obj;
                ov1Var.M9 = !z;
                if (z) {
                    if (ov1Var.x9 != null) {
                        ov1Var.Ac(0.0f);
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
                ov1Var.cd();
                return;
            case 1:
                v87 v87Var = (v87) obj;
                p87 p87Var = v87Var.e;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = v87Var.s;
                b97 b97Var = v87Var.d0;
                if (b97Var.s) {
                    if (!z) {
                        if (actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b > 0.0f) {
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
                            return;
                        }
                        return;
                    } else if (p87Var.v - p87Var.u > fg7.s1(b97Var.x).l4.W1.f()) {
                        v87Var.f();
                        return;
                    } else {
                        nrb nrbVar = p87Var.W;
                        if (nrbVar != null) {
                            z77Var = ((yc2) nrbVar).getMessageObject();
                        }
                        z77 a = v87Var.a(z77Var);
                        d87 d87Var = b97Var.d;
                        if (d87Var.d == null) {
                            int i = p87Var.u;
                            d87Var.e = i;
                            int i2 = p87Var.v;
                            d87Var.f = i2;
                            d87Var.d = dv1.b(i, i2, a);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(v87Var.J);
                            return;
                        }
                        return;
                    }
                }
                return;
            default:
                ya8 ya8Var = (ya8) obj;
                ta8 ta8Var = ya8Var.G1;
                boolean w = ya8Var.A0.W.w();
                ohb ohbVar = ((fhb) ta8Var).d;
                ohbVar.j1 = w;
                ohbVar.U();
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
                        ov1Var.L5(false);
                    }
                }
                ov1Var.i6();
                ov1Var.N3.j(58, 0L, null);
                return;
            default:
                return;
        }
    }
}

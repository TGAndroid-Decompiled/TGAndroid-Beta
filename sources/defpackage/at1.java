package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class at1 extends t8f {
    public final byte a;
    public final Object b;

    public at1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(boolean z) {
        byte b = this.a;
        k97 k97Var = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                gw1 gw1Var = (gw1) obj;
                gw1Var.M9 = !z;
                if (z) {
                    if (gw1Var.x9 != null) {
                        gw1Var.Cc(0.0f);
                        gw1Var.x9 = null;
                    }
                    gw1Var.y9 = false;
                    gw1Var.E9 = false;
                    yt1 yt1Var = gw1Var.G9;
                    if (yt1Var != null) {
                        ul.r(yt1Var.I);
                        yt1Var.a();
                    }
                }
                gw1Var.fd();
                return;
            case 1:
                ga7 ga7Var = (ga7) obj;
                aa7 aa7Var = ga7Var.e;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ga7Var.s;
                ma7 ma7Var = ga7Var.d0;
                if (ma7Var.s) {
                    if (!z) {
                        if (actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b > 0.0f) {
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
                            return;
                        }
                        return;
                    } else if (aa7Var.v - aa7Var.u > qh7.s1(ma7Var.x).n4.Y1.f()) {
                        ga7Var.f();
                        return;
                    } else {
                        aub aubVar = aa7Var.W;
                        if (aubVar != null) {
                            k97Var = ((qd2) aubVar).getMessageObject();
                        }
                        k97 a = ga7Var.a(k97Var);
                        o97 o97Var = ma7Var.d;
                        if (o97Var.d == null) {
                            int i = aa7Var.u;
                            o97Var.e = i;
                            int i2 = aa7Var.v;
                            o97Var.f = i2;
                            o97Var.d = vv1.b(i, i2, a);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(ga7Var.J);
                            return;
                        }
                        return;
                    }
                }
                return;
            default:
                dd8 dd8Var = (dd8) obj;
                zc8 zc8Var = dd8Var.q1;
                boolean w = dd8Var.k0.W.w();
                dkb dkbVar = ((ujb) zc8Var).d;
                dkbVar.j1 = w;
                dkbVar.U();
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
                        gw1Var.L5(false);
                    }
                }
                gw1Var.i6();
                gw1Var.N3.j(58, 0L, null);
                return;
            default:
                return;
        }
    }
}

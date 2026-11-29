package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class us1 extends l3f {
    public final byte a;
    public final Object b;

    public us1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(boolean z) {
        byte b = this.a;
        s67 s67Var = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                zv1 zv1Var = (zv1) obj;
                zv1Var.L9 = !z;
                if (z) {
                    if (zv1Var.w9 != null) {
                        zv1Var.Cc(0.0f);
                        zv1Var.w9 = null;
                    }
                    zv1Var.x9 = false;
                    zv1Var.D9 = false;
                    st1 st1Var = zv1Var.F9;
                    if (st1Var != null) {
                        hm.r(st1Var.I);
                        st1Var.a();
                    }
                }
                zv1Var.ed();
                return;
            case 1:
                n77 n77Var = (n77) obj;
                h77 h77Var = n77Var.e;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = n77Var.s;
                t77 t77Var = n77Var.d0;
                if (t77Var.s) {
                    if (!z) {
                        if (actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b > 0.0f) {
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
                            return;
                        }
                        return;
                    } else if (h77Var.v - h77Var.u > ye7.t1(t77Var.x).m4.V1.f()) {
                        n77Var.f();
                        return;
                    } else {
                        jpb jpbVar = h77Var.W;
                        if (jpbVar != null) {
                            s67Var = ((bd2) jpbVar).getMessageObject();
                        }
                        s67 a = n77Var.a(s67Var);
                        w67 w67Var = t77Var.d;
                        if (w67Var.d == null) {
                            int i = h77Var.u;
                            w67Var.e = i;
                            int i2 = h77Var.v;
                            w67Var.f = i2;
                            w67Var.d = ov1.b(i, i2, a);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(n77Var.J);
                            return;
                        }
                        return;
                    }
                }
                return;
            default:
                x88 x88Var = (x88) obj;
                s88 s88Var = x88Var.G1;
                boolean w = x88Var.A0.W.w();
                lfb lfbVar = ((cfb) s88Var).d;
                lfbVar.j1 = w;
                lfbVar.U();
                return;
        }
    }

    @Override
    public final void b() {
        a aVar;
        a aVar2;
        switch (this.a) {
            case 0:
                zv1 zv1Var = (zv1) this.b;
                aVar = ((e) zv1Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) zv1Var).actionBar;
                    if (aVar2.z()) {
                        zv1Var.L5(false);
                    }
                }
                zv1Var.i6();
                zv1Var.N3.j(58, 0L, null);
                return;
            default:
                return;
        }
    }
}

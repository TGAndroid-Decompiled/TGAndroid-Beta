package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class su1 extends npf {
    public final byte a;
    public final Object b;

    public su1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(boolean z) {
        byte b = this.a;
        fi7 fi7Var = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                yx1 yx1Var = (yx1) obj;
                yx1Var.S9 = !z;
                if (z) {
                    if (yx1Var.D9 != null) {
                        yx1Var.Mc(0.0f);
                        yx1Var.D9 = null;
                    }
                    yx1Var.E9 = false;
                    yx1Var.K9 = false;
                    pv1 pv1Var = yx1Var.M9;
                    if (pv1Var != null) {
                        cn.r(pv1Var.L);
                        pv1Var.a();
                    }
                }
                yx1Var.rd();
                return;
            case 1:
                aj7 aj7Var = (aj7) obj;
                ui7 ui7Var = aj7Var.e;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = aj7Var.s;
                gj7 gj7Var = aj7Var.g0;
                if (gj7Var.s) {
                    if (!z) {
                        if (actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b > 0.0f) {
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
                            return;
                        }
                        return;
                    } else if (ui7Var.v - ui7Var.u > pq7.v1(gj7Var.x).r4.c2.f()) {
                        aj7Var.f();
                        return;
                    } else {
                        t6c t6cVar = ui7Var.W;
                        if (t6cVar != null) {
                            fi7Var = ((eg2) t6cVar).getMessageObject();
                        }
                        fi7 a = aj7Var.a(fi7Var);
                        ji7 ji7Var = gj7Var.d;
                        if (ji7Var.d == null) {
                            int i = ui7Var.u;
                            ji7Var.e = i;
                            int i2 = ui7Var.v;
                            ji7Var.f = i2;
                            ji7Var.d = nx1.b(i, i2, a);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(aj7Var.M);
                            return;
                        }
                        return;
                    }
                }
                return;
            default:
                jn8 jn8Var = (jn8) obj;
                fn8 fn8Var = jn8Var.u1;
                boolean w = jn8Var.o0.c0.w();
                lwb lwbVar = ((cwb) fn8Var).d;
                lwbVar.m1 = w;
                lwbVar.U();
                return;
        }
    }

    @Override
    public final void b() {
        a aVar;
        a aVar2;
        switch (this.a) {
            case 0:
                yx1 yx1Var = (yx1) this.b;
                aVar = ((e) yx1Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) yx1Var).actionBar;
                    if (aVar2.D()) {
                        yx1Var.R5(false);
                    }
                }
                yx1Var.o6();
                yx1Var.R3.j(58, 0L, null);
                return;
            default:
                return;
        }
    }
}

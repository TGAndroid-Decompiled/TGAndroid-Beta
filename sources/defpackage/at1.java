package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class at1 extends v3i {
    public final byte a;
    public final Object b;

    public at1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(boolean z) {
        byte b = this.a;
        dc7 dc7Var = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                yv1 yv1Var = (yv1) obj;
                yv1Var.T9 = !z;
                if (z) {
                    if (yv1Var.E9 != null) {
                        yv1Var.Sc(0.0f);
                        yv1Var.E9 = null;
                    }
                    yv1Var.F9 = false;
                    yv1Var.L9 = false;
                    vt1 vt1Var = yv1Var.N9;
                    if (vt1Var != null) {
                        nm.r(vt1Var.L);
                        vt1Var.a();
                    }
                }
                yv1Var.yd();
                return;
            case 1:
                wc7 wc7Var = (wc7) obj;
                rc7 rc7Var = wc7Var.e;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = wc7Var.s;
                cd7 cd7Var = wc7Var.g0;
                if (cd7Var.s) {
                    if (!z) {
                        if (actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b > 0.0f) {
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
                            return;
                        }
                        return;
                    } else if (rc7Var.v - rc7Var.u > mk7.w1(cd7Var.x).r4.f2.f()) {
                        wc7Var.f();
                        return;
                    } else {
                        fke fkeVar = rc7Var.W;
                        if (fkeVar != null) {
                            dc7Var = ((pd2) fkeVar).getMessageObject();
                        }
                        dc7 a = wc7Var.a(dc7Var);
                        hc7 hc7Var = cd7Var.d;
                        if (hc7Var.d == null) {
                            int i = rc7Var.u;
                            hc7Var.e = i;
                            int i2 = rc7Var.v;
                            hc7Var.f = i2;
                            hc7Var.d = pv1.b(i, i2, a);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(wc7Var.M);
                            return;
                        }
                        return;
                    }
                }
                return;
            default:
                tg8 tg8Var = (tg8) obj;
                pg8 pg8Var = tg8Var.u1;
                boolean w = tg8Var.o0.c0.w();
                lmb lmbVar = ((cmb) pg8Var).d;
                lmbVar.m1 = w;
                lmbVar.U();
                return;
        }
    }

    @Override
    public final void b() {
        a aVar;
        a aVar2;
        switch (this.a) {
            case 0:
                yv1 yv1Var = (yv1) this.b;
                aVar = ((e) yv1Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) yv1Var).actionBar;
                    if (aVar2.D()) {
                        yv1Var.S5(false);
                    }
                }
                yv1Var.o6();
                yv1Var.R3.j(58, 0L, null);
                return;
            default:
                return;
        }
    }
}

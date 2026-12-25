package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class qu1 extends hof {
    public final byte a;
    public final Object b;

    public qu1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(boolean z) {
        byte b = this.a;
        qh7 qh7Var = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                wx1 wx1Var = (wx1) obj;
                wx1Var.S9 = !z;
                if (z) {
                    if (wx1Var.D9 != null) {
                        wx1Var.Nc(0.0f);
                        wx1Var.D9 = null;
                    }
                    wx1Var.E9 = false;
                    wx1Var.K9 = false;
                    nv1 nv1Var = wx1Var.M9;
                    if (nv1Var != null) {
                        cn.r(nv1Var.L);
                        nv1Var.a();
                    }
                }
                wx1Var.sd();
                return;
            case 1:
                mi7 mi7Var = (mi7) obj;
                gi7 gi7Var = mi7Var.e;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = mi7Var.s;
                si7 si7Var = mi7Var.g0;
                if (si7Var.s) {
                    if (!z) {
                        if (actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b > 0.0f) {
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
                            return;
                        }
                        return;
                    } else if (gi7Var.v - gi7Var.u > cq7.w1(si7Var.x).r4.c2.f()) {
                        mi7Var.f();
                        return;
                    } else {
                        m5c m5cVar = gi7Var.W;
                        if (m5cVar != null) {
                            qh7Var = ((dg2) m5cVar).getMessageObject();
                        }
                        qh7 a = mi7Var.a(qh7Var);
                        uh7 uh7Var = si7Var.d;
                        if (uh7Var.d == null) {
                            int i = gi7Var.u;
                            uh7Var.e = i;
                            int i2 = gi7Var.v;
                            uh7Var.f = i2;
                            uh7Var.d = lx1.b(i, i2, a);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(mi7Var.M);
                            return;
                        }
                        return;
                    }
                }
                return;
            default:
                jm8 jm8Var = (jm8) obj;
                fm8 fm8Var = jm8Var.u1;
                boolean w = jm8Var.o0.c0.w();
                nvb nvbVar = ((evb) fm8Var).d;
                nvbVar.m1 = w;
                nvbVar.U();
                return;
        }
    }

    @Override
    public final void b() {
        a aVar;
        a aVar2;
        switch (this.a) {
            case 0:
                wx1 wx1Var = (wx1) this.b;
                aVar = ((e) wx1Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) wx1Var).actionBar;
                    if (aVar2.E()) {
                        wx1Var.R5(false);
                    }
                }
                wx1Var.o6();
                wx1Var.R3.j(58, 0L, null);
                return;
            default:
                return;
        }
    }
}

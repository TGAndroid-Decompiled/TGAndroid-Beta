package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class vs1 extends u6f {
    public final byte a;
    public final Object b;

    public vs1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(boolean z) {
        byte b = this.a;
        u87 u87Var = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                cw1 cw1Var = (cw1) obj;
                cw1Var.M9 = !z;
                if (z) {
                    if (cw1Var.x9 != null) {
                        cw1Var.Ac(0.0f);
                        cw1Var.x9 = null;
                    }
                    cw1Var.y9 = false;
                    cw1Var.E9 = false;
                    ut1 ut1Var = cw1Var.G9;
                    if (ut1Var != null) {
                        pl.r(ut1Var.I);
                        ut1Var.a();
                    }
                }
                cw1Var.dd();
                return;
            case 1:
                q97 q97Var = (q97) obj;
                k97 k97Var = q97Var.e;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = q97Var.s;
                w97 w97Var = q97Var.d0;
                if (w97Var.s) {
                    if (!z) {
                        if (actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b > 0.0f) {
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
                            return;
                        }
                        return;
                    } else if (k97Var.v - k97Var.u > ah7.s1(w97Var.x).n4.X1.f()) {
                        q97Var.f();
                        return;
                    } else {
                        gsb gsbVar = k97Var.W;
                        if (gsbVar != null) {
                            u87Var = ((md2) gsbVar).getMessageObject();
                        }
                        u87 a = q97Var.a(u87Var);
                        y87 y87Var = w97Var.d;
                        if (y87Var.d == null) {
                            int i = k97Var.u;
                            y87Var.e = i;
                            int i2 = k97Var.v;
                            y87Var.f = i2;
                            y87Var.d = rv1.b(i, i2, a);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(q97Var.J);
                            return;
                        }
                        return;
                    }
                }
                return;
            default:
                ob8 ob8Var = (ob8) obj;
                jb8 jb8Var = ob8Var.K1;
                boolean w = ob8Var.E0.W.w();
                hib hibVar = ((yhb) jb8Var).d;
                hibVar.j1 = w;
                hibVar.U();
                return;
        }
    }

    @Override
    public final void b() {
        a aVar;
        a aVar2;
        switch (this.a) {
            case 0:
                cw1 cw1Var = (cw1) this.b;
                aVar = ((e) cw1Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) cw1Var).actionBar;
                    if (aVar2.B()) {
                        cw1Var.L5(false);
                    }
                }
                cw1Var.i6();
                cw1Var.N3.j(58, 0L, null);
                return;
            default:
                return;
        }
    }
}

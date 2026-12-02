package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class us1 extends v6f {
    public final byte a;
    public final Object b;

    public us1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(boolean z) {
        byte b = this.a;
        t87 t87Var = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                bw1 bw1Var = (bw1) obj;
                bw1Var.M9 = !z;
                if (z) {
                    if (bw1Var.x9 != null) {
                        bw1Var.Bc(0.0f);
                        bw1Var.x9 = null;
                    }
                    bw1Var.y9 = false;
                    bw1Var.E9 = false;
                    tt1 tt1Var = bw1Var.G9;
                    if (tt1Var != null) {
                        ol.r(tt1Var.I);
                        tt1Var.a();
                    }
                }
                bw1Var.dd();
                return;
            case 1:
                p97 p97Var = (p97) obj;
                j97 j97Var = p97Var.e;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = p97Var.s;
                v97 v97Var = p97Var.d0;
                if (v97Var.s) {
                    if (!z) {
                        if (actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b > 0.0f) {
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
                            return;
                        }
                        return;
                    } else if (j97Var.v - j97Var.u > zg7.s1(v97Var.x).l4.W1.f()) {
                        p97Var.f();
                        return;
                    } else {
                        gsb gsbVar = j97Var.W;
                        if (gsbVar != null) {
                            t87Var = ((ld2) gsbVar).getMessageObject();
                        }
                        t87 a = p97Var.a(t87Var);
                        x87 x87Var = v97Var.d;
                        if (x87Var.d == null) {
                            int i = j97Var.u;
                            x87Var.e = i;
                            int i2 = j97Var.v;
                            x87Var.f = i2;
                            x87Var.d = qv1.b(i, i2, a);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(p97Var.J);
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
                bw1 bw1Var = (bw1) this.b;
                aVar = ((e) bw1Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) bw1Var).actionBar;
                    if (aVar2.B()) {
                        bw1Var.L5(false);
                    }
                }
                bw1Var.i6();
                bw1Var.N3.j(58, 0L, null);
                return;
            default:
                return;
        }
    }
}

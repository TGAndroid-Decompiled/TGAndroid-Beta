package defpackage;

import android.view.View;
public final class hu extends j11 {
    public final byte d = 1;
    public final Object e;
    public final Object f;
    public final Object g;

    public hu(lv1 lv1Var, t87 t87Var, ld2 ld2Var) {
        this.g = lv1Var;
        this.e = t87Var;
        this.f = ld2Var;
    }

    @Override
    public final void b() {
        switch (this.d) {
            case 0:
                sm5 sm5Var = (sm5) this.e;
                sm5Var.c.m(sm5Var.w, true);
                View view = sm5Var.s;
                if (view != null) {
                    view.invalidate();
                }
                c(false);
                return;
            default:
                super.b();
                return;
        }
    }

    @Override
    public final void c(boolean z) {
        switch (this.d) {
            case 1:
                if (!z) {
                    ol.e3(new aq1(((lv1) this.g).a, (byte) 7), 250L);
                    return;
                }
                return;
            default:
                super.c(z);
                return;
        }
    }

    @Override
    public final void d() {
        View view;
        byte b = this.d;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                oa6 oa6Var = (oa6) obj3;
                sm5 sm5Var = (sm5) obj2;
                sm5Var.getClass();
                ka6 ka6Var = sm5Var.c;
                nw nwVar = (nw) obj;
                if (nwVar != null) {
                    view = nwVar.b;
                } else {
                    view = null;
                }
                sm5Var.s = view;
                nrb nrbVar = (nrb) oa6Var.i;
                ka6Var.m(sm5Var.w, true);
                if (nwVar != null) {
                    sm5Var.w = ka6.j(nwVar.d, oa6Var.i, 0.0f);
                    int w0 = xtb.w0(null, xtb.Ce, false);
                    sm5Var.w.g(xtb.p1(0.8f, w0), xtb.p1(1.3f, w0), xtb.p1(1.0f, w0), xtb.p1(4.0f, w0));
                    sm5Var.w.x.setStrokeWidth(ol.O(1.25f));
                    ka6Var.b(sm5Var.w, nwVar);
                }
                View view2 = sm5Var.s;
                if (view2 != null) {
                    view2.invalidate();
                }
                super.d();
                return;
            default:
                bw1 bw1Var = ((lv1) obj3).a;
                bw1Var.pc = ((t87) obj2).e1();
                bw1Var.qc = 0;
                bw1Var.rc = null;
                ((ld2) obj).invalidate();
                return;
        }
    }

    public hu(sm5 sm5Var, nw nwVar, oa6 oa6Var) {
        this.e = sm5Var;
        this.f = nwVar;
        this.g = oa6Var;
    }
}

package defpackage;

import android.view.View;
public final class hu extends j11 {
    public final byte d = 1;
    public final Object e;
    public final Object f;
    public final Object g;

    public hu(lv1 lv1Var, s87 s87Var, ld2 ld2Var) {
        this.g = lv1Var;
        this.e = s87Var;
        this.f = ld2Var;
    }

    @Override
    public final void b() {
        switch (this.d) {
            case 0:
                rm5 rm5Var = (rm5) this.e;
                rm5Var.c.m(rm5Var.w, true);
                View view = rm5Var.s;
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
                na6 na6Var = (na6) obj3;
                rm5 rm5Var = (rm5) obj2;
                rm5Var.getClass();
                ja6 ja6Var = rm5Var.c;
                nw nwVar = (nw) obj;
                if (nwVar != null) {
                    view = nwVar.b;
                } else {
                    view = null;
                }
                rm5Var.s = view;
                mrb mrbVar = (mrb) na6Var.i;
                ja6Var.m(rm5Var.w, true);
                if (nwVar != null) {
                    rm5Var.w = ja6.j(nwVar.d, na6Var.i, 0.0f);
                    int w0 = wtb.w0(null, wtb.Ce, false);
                    rm5Var.w.g(wtb.p1(0.8f, w0), wtb.p1(1.3f, w0), wtb.p1(1.0f, w0), wtb.p1(4.0f, w0));
                    rm5Var.w.x.setStrokeWidth(ol.O(1.25f));
                    ja6Var.b(rm5Var.w, nwVar);
                }
                View view2 = rm5Var.s;
                if (view2 != null) {
                    view2.invalidate();
                }
                super.d();
                return;
            default:
                bw1 bw1Var = ((lv1) obj3).a;
                bw1Var.pc = ((s87) obj2).e1();
                bw1Var.qc = 0;
                bw1Var.rc = null;
                ((ld2) obj).invalidate();
                return;
        }
    }

    public hu(rm5 rm5Var, nw nwVar, na6 na6Var) {
        this.e = rm5Var;
        this.f = nwVar;
        this.g = na6Var;
    }
}

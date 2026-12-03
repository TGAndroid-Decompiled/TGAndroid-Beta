package defpackage;

import android.view.View;
public final class iu extends k11 {
    public final byte d = 1;
    public final Object e;
    public final Object f;
    public final Object g;

    public iu(mv1 mv1Var, u87 u87Var, md2 md2Var) {
        this.g = mv1Var;
        this.e = u87Var;
        this.f = md2Var;
    }

    @Override
    public final void b() {
        switch (this.d) {
            case 0:
                tm5 tm5Var = (tm5) this.e;
                tm5Var.c.m(tm5Var.w, true);
                View view = tm5Var.s;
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
                    pl.f3(new bq1(((mv1) this.g).a, (byte) 7), 250L);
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
                pa6 pa6Var = (pa6) obj3;
                tm5 tm5Var = (tm5) obj2;
                tm5Var.getClass();
                la6 la6Var = tm5Var.c;
                ow owVar = (ow) obj;
                if (owVar != null) {
                    view = owVar.b;
                } else {
                    view = null;
                }
                tm5Var.s = view;
                nrb nrbVar = (nrb) pa6Var.i;
                la6Var.m(tm5Var.w, true);
                if (owVar != null) {
                    tm5Var.w = la6.j(owVar.d, pa6Var.i, 0.0f);
                    int w0 = wtb.w0(null, wtb.Ce, false);
                    tm5Var.w.g(wtb.p1(0.8f, w0), wtb.p1(1.3f, w0), wtb.p1(1.0f, w0), wtb.p1(4.0f, w0));
                    tm5Var.w.x.setStrokeWidth(pl.O(1.25f));
                    la6Var.b(tm5Var.w, owVar);
                }
                View view2 = tm5Var.s;
                if (view2 != null) {
                    view2.invalidate();
                }
                super.d();
                return;
            default:
                cw1 cw1Var = ((mv1) obj3).a;
                cw1Var.pc = ((u87) obj2).f1();
                cw1Var.qc = 0;
                cw1Var.rc = null;
                ((md2) obj).invalidate();
                return;
        }
    }

    public iu(tm5 tm5Var, ow owVar, pa6 pa6Var) {
        this.e = tm5Var;
        this.f = owVar;
        this.g = pa6Var;
    }
}

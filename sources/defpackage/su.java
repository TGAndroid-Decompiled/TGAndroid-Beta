package defpackage;

import android.view.View;
public final class su extends u11 {
    public final byte d = 0;
    public final Object e;
    public final Object f;
    public final Object g;

    public su(uv1 uv1Var, pa7 pa7Var, vd2 vd2Var) {
        this.g = uv1Var;
        this.e = pa7Var;
        this.f = vd2Var;
    }

    @Override
    public final void b() {
        switch (this.d) {
            case 0:
                ko5 ko5Var = (ko5) this.e;
                ko5Var.c.m(ko5Var.w, true);
                View view = ko5Var.s;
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
                    bm.g3(new mq1(((uv1) this.g).a, (byte) 8), 250L);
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
                jc6 jc6Var = (jc6) obj3;
                ko5 ko5Var = (ko5) obj2;
                ko5Var.getClass();
                fc6 fc6Var = ko5Var.c;
                yw ywVar = (yw) obj;
                if (ywVar != null) {
                    view = ywVar.b;
                } else {
                    view = null;
                }
                ko5Var.s = view;
                dub dubVar = (dub) jc6Var.i;
                fc6Var.m(ko5Var.w, true);
                if (ywVar != null) {
                    ko5Var.w = fc6.j(ywVar.d, jc6Var.i, 0.0f);
                    int x0 = nwb.x0(null, nwb.Ce, false);
                    ko5Var.w.g(nwb.r1(0.8f, x0), nwb.r1(1.3f, x0), nwb.r1(1.0f, x0), nwb.r1(4.0f, x0));
                    ko5Var.w.x.setStrokeWidth(bm.O(1.25f));
                    fc6Var.b(ko5Var.w, ywVar);
                }
                View view2 = ko5Var.s;
                if (view2 != null) {
                    view2.invalidate();
                }
                super.d();
                return;
            default:
                kw1 kw1Var = ((uv1) obj3).a;
                kw1Var.uc = ((pa7) obj2).f1();
                kw1Var.vc = 0;
                kw1Var.wc = null;
                ((vd2) obj).invalidate();
                return;
        }
    }

    public su(ko5 ko5Var, yw ywVar, jc6 jc6Var) {
        this.e = ko5Var;
        this.f = ywVar;
        this.g = jc6Var;
    }
}

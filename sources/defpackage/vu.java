package defpackage;

import android.view.View;
public final class vu extends l11 {
    public final byte d = 1;
    public final Object e;
    public final Object f;
    public final Object g;

    public vu(jv1 jv1Var, s67 s67Var, bd2 bd2Var) {
        this.g = jv1Var;
        this.e = s67Var;
        this.f = bd2Var;
    }

    @Override
    public final void b() {
        switch (this.d) {
            case 0:
                rk5 rk5Var = (rk5) this.e;
                rk5Var.c.m(rk5Var.w, true);
                View view = rk5Var.s;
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
                    hm.d3(new zp1(((jv1) this.g).a, (byte) 7), 250L);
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
                o86 o86Var = (o86) obj3;
                rk5 rk5Var = (rk5) obj2;
                rk5Var.getClass();
                k86 k86Var = rk5Var.c;
                bx bxVar = (bx) obj;
                if (bxVar != null) {
                    view = bxVar.b;
                } else {
                    view = null;
                }
                rk5Var.s = view;
                qob qobVar = (qob) o86Var.i;
                k86Var.m(rk5Var.w, true);
                if (bxVar != null) {
                    rk5Var.w = k86.j(bxVar.d, o86Var.i, 0.0f);
                    int w0 = brb.w0(null, brb.Ce, false);
                    rk5Var.w.g(brb.p1(0.8f, w0), brb.p1(1.3f, w0), brb.p1(1.0f, w0), brb.p1(4.0f, w0));
                    rk5Var.w.x.setStrokeWidth(hm.N(1.25f));
                    k86Var.b(rk5Var.w, bxVar);
                }
                View view2 = rk5Var.s;
                if (view2 != null) {
                    view2.invalidate();
                }
                super.d();
                return;
            default:
                zv1 zv1Var = ((jv1) obj3).a;
                zv1Var.oc = ((s67) obj2).e1();
                zv1Var.pc = 0;
                zv1Var.qc = null;
                ((bd2) obj).invalidate();
                return;
        }
    }

    public vu(rk5 rk5Var, bx bxVar, o86 o86Var) {
        this.e = rk5Var;
        this.f = bxVar;
        this.g = o86Var;
    }
}

package defpackage;

import android.view.View;
public final class su extends r11 {
    public final byte d = 1;
    public final Object e;
    public final Object f;
    public final Object g;

    public su(jv1 jv1Var, fc7 fc7Var, yd2 yd2Var) {
        this.g = jv1Var;
        this.e = fc7Var;
        this.f = yd2Var;
    }

    @Override
    public final void b() {
        switch (this.d) {
            case 0:
                up5 up5Var = (up5) this.e;
                up5Var.c.m(up5Var.w, true);
                View view = up5Var.s;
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
                    bm.h3(new eq1(((jv1) this.g).a, (byte) 9), 250L);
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
                vd6 vd6Var = (vd6) obj3;
                up5 up5Var = (up5) obj2;
                up5Var.getClass();
                rd6 rd6Var = up5Var.c;
                yw ywVar = (yw) obj;
                if (ywVar != null) {
                    view = ywVar.b;
                } else {
                    view = null;
                }
                up5Var.s = view;
                dyb dybVar = (dyb) vd6Var.i;
                rd6Var.m(up5Var.w, true);
                if (ywVar != null) {
                    up5Var.w = rd6.j(ywVar.d, vd6Var.i, 0.0f);
                    int v0 = p0c.v0(null, p0c.we, false);
                    up5Var.w.h(p0c.p1(0.8f, v0), p0c.p1(1.3f, v0), p0c.p1(1.0f, v0), p0c.p1(4.0f, v0));
                    up5Var.w.x.setStrokeWidth(bm.O(1.25f));
                    rd6Var.b(up5Var.w, ywVar);
                }
                View view2 = up5Var.s;
                if (view2 != null) {
                    view2.invalidate();
                }
                super.d();
                return;
            default:
                zv1 zv1Var = ((jv1) obj3).a;
                zv1Var.Ac = ((fc7) obj2).i1();
                zv1Var.Bc = 0;
                zv1Var.Cc = null;
                ((yd2) obj).invalidate();
                return;
        }
    }

    public su(up5 up5Var, yw ywVar, vd6 vd6Var) {
        this.e = up5Var;
        this.f = ywVar;
        this.g = vd6Var;
    }
}

package defpackage;

import android.view.View;
public final class vt extends m01 {
    public final byte d = 1;
    public final Object e;
    public final Object f;
    public final Object g;

    public vt(mu1 mu1Var, y57 y57Var, ec2 ec2Var) {
        this.g = mu1Var;
        this.e = y57Var;
        this.f = ec2Var;
    }

    @Override
    public final void b() {
        switch (this.d) {
            case 0:
                wj5 wj5Var = (wj5) this.e;
                wj5Var.c.m(wj5Var.w, true);
                View view = wj5Var.s;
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
                    gl.e3(new bp1(((mu1) this.g).a, (byte) 7), 250L);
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
                t76 t76Var = (t76) obj3;
                wj5 wj5Var = (wj5) obj2;
                wj5Var.getClass();
                p76 p76Var = wj5Var.c;
                bw bwVar = (bw) obj;
                if (bwVar != null) {
                    view = bwVar.b;
                } else {
                    view = null;
                }
                wj5Var.s = view;
                eob eobVar = (eob) t76Var.i;
                p76Var.m(wj5Var.w, true);
                if (bwVar != null) {
                    wj5Var.w = p76.j(bwVar.d, t76Var.i, 0.0f);
                    int w0 = pqb.w0(null, pqb.Ce, false);
                    wj5Var.w.g(pqb.p1(0.8f, w0), pqb.p1(1.3f, w0), pqb.p1(1.0f, w0), pqb.p1(4.0f, w0));
                    wj5Var.w.x.setStrokeWidth(gl.O(1.25f));
                    p76Var.b(wj5Var.w, bwVar);
                }
                View view2 = wj5Var.s;
                if (view2 != null) {
                    view2.invalidate();
                }
                super.d();
                return;
            default:
                cv1 cv1Var = ((mu1) obj3).a;
                cv1Var.mc = ((y57) obj2).e1();
                cv1Var.nc = 0;
                cv1Var.oc = null;
                ((ec2) obj).invalidate();
                return;
        }
    }

    public vt(wj5 wj5Var, bw bwVar, t76 t76Var) {
        this.e = wj5Var;
        this.f = bwVar;
        this.g = t76Var;
    }
}

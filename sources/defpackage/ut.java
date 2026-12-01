package defpackage;

import android.view.View;
public final class ut extends x01 {
    public final byte d = 0;
    public final Object e;
    public final Object f;
    public final Object g;

    public ut(yu1 yu1Var, z77 z77Var, yc2 yc2Var) {
        this.g = yu1Var;
        this.e = z77Var;
        this.f = yc2Var;
    }

    @Override
    public final void b() {
        switch (this.d) {
            case 0:
                xl5 xl5Var = (xl5) this.e;
                xl5Var.c.m(xl5Var.w, true);
                View view = xl5Var.s;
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
                    gl.e3(new np1(((yu1) this.g).a, (byte) 7), 250L);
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
                u96 u96Var = (u96) obj3;
                xl5 xl5Var = (xl5) obj2;
                xl5Var.getClass();
                q96 q96Var = xl5Var.c;
                aw awVar = (aw) obj;
                if (awVar != null) {
                    view = awVar.b;
                } else {
                    view = null;
                }
                xl5Var.s = view;
                uqb uqbVar = (uqb) u96Var.i;
                q96Var.m(xl5Var.w, true);
                if (awVar != null) {
                    xl5Var.w = q96.j(awVar.d, u96Var.i, 0.0f);
                    int w0 = etb.w0(null, etb.Ce, false);
                    xl5Var.w.g(etb.p1(0.8f, w0), etb.p1(1.3f, w0), etb.p1(1.0f, w0), etb.p1(4.0f, w0));
                    xl5Var.w.x.setStrokeWidth(gl.O(1.25f));
                    q96Var.b(xl5Var.w, awVar);
                }
                View view2 = xl5Var.s;
                if (view2 != null) {
                    view2.invalidate();
                }
                super.d();
                return;
            default:
                ov1 ov1Var = ((yu1) obj3).a;
                ov1Var.pc = ((z77) obj2).e1();
                ov1Var.qc = 0;
                ov1Var.rc = null;
                ((yc2) obj).invalidate();
                return;
        }
    }

    public ut(xl5 xl5Var, aw awVar, u96 u96Var) {
        this.e = xl5Var;
        this.f = awVar;
        this.g = u96Var;
    }
}

package defpackage;

import android.view.View;
public final class sv extends f31 {
    public final byte d = 1;
    public final Object e;
    public final Object f;
    public final Object g;

    public sv(bx1 bx1Var, vh7 vh7Var, wf2 wf2Var) {
        this.g = bx1Var;
        this.e = vh7Var;
        this.f = wf2Var;
    }

    @Override
    public final void b() {
        switch (this.d) {
            case 0:
                zu5 zu5Var = (zu5) this.e;
                zu5Var.c.m(zu5Var.w, true);
                View view = zu5Var.s;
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
                    an.i3(new vr1(((bx1) this.g).a, (byte) 9), 250L);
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
                qj6 qj6Var = (qj6) obj3;
                zu5 zu5Var = (zu5) obj2;
                zu5Var.getClass();
                mj6 mj6Var = zu5Var.c;
                yx yxVar = (yx) obj;
                if (yxVar != null) {
                    view = yxVar.b;
                } else {
                    view = null;
                }
                zu5Var.s = view;
                epd epdVar = (epd) qj6Var.i;
                mj6Var.m(zu5Var.w, true);
                if (yxVar != null) {
                    zu5Var.w = mj6.j(yxVar.d, qj6Var.i, 0.0f);
                    int v0 = ord.v0(null, ord.we, false);
                    zu5Var.w.h(ord.q1(0.8f, v0), ord.q1(1.3f, v0), ord.q1(1.0f, v0), ord.q1(4.0f, v0));
                    zu5Var.w.x.setStrokeWidth(an.O(1.25f));
                    mj6Var.b(zu5Var.w, yxVar);
                }
                View view2 = zu5Var.s;
                if (view2 != null) {
                    view2.invalidate();
                }
                super.d();
                return;
            default:
                rx1 rx1Var = ((bx1) obj3).a;
                rx1Var.Gc = ((vh7) obj2).i1();
                rx1Var.Hc = 0;
                rx1Var.Ic = null;
                ((wf2) obj).invalidate();
                return;
        }
    }

    public sv(zu5 zu5Var, yx yxVar, qj6 qj6Var) {
        this.e = zu5Var;
        this.f = yxVar;
        this.g = qj6Var;
    }
}

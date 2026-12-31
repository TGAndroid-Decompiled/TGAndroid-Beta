package defpackage;

import android.text.style.CharacterStyle;
import android.view.View;
public final class fv extends t11 {
    public final byte d;
    public final Object e;
    public final Object f;
    public final Object g;

    public fv(gm5 gm5Var, gx gxVar, ba6 ba6Var) {
        this.d = (byte) 0;
        this.e = gm5Var;
        this.f = gxVar;
        this.g = ba6Var;
    }

    @Override
    public final void b() {
        switch (this.d) {
            case 0:
                gm5 gm5Var = (gm5) this.e;
                gm5Var.c.m(gm5Var.w, true);
                View view = gm5Var.s;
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
                    pm.i3(new tp1(((iu1) this.g).a, (byte) 9), 250L);
                    return;
                }
                return;
            case 2:
                if (!z) {
                    pm.i3(new pt6((aa6) this.e, (byte) 28), 240L);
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
        Object obj2 = this.g;
        Object obj3 = this.e;
        switch (b) {
            case 0:
                ba6 ba6Var = (ba6) obj2;
                gm5 gm5Var = (gm5) obj3;
                gm5Var.getClass();
                x96 x96Var = gm5Var.c;
                gx gxVar = (gx) obj;
                if (gxVar != null) {
                    view = gxVar.b;
                } else {
                    view = null;
                }
                gm5Var.s = view;
                ose oseVar = (ose) ba6Var.i;
                x96Var.m(gm5Var.w, true);
                if (gxVar != null) {
                    gm5Var.w = x96.j(gxVar.d, ba6Var.i, 0.0f);
                    int v0 = ave.v0(null, ave.we, false);
                    gm5Var.w.g(ave.q1(0.8f, v0), ave.q1(1.3f, v0), ave.q1(1.0f, v0), ave.q1(4.0f, v0));
                    gm5Var.w.x.setStrokeWidth(pm.O(1.25f));
                    x96Var.b(gm5Var.w, gxVar);
                }
                View view2 = gm5Var.s;
                if (view2 != null) {
                    view2.invalidate();
                }
                super.d();
                return;
            case 1:
                wu1 wu1Var = ((iu1) obj2).a;
                wu1Var.Gc = ((z77) obj3).j1();
                wu1Var.Hc = 0;
                wu1Var.Ic = null;
                ((hc2) obj).invalidate();
                return;
            default:
                aa6 aa6Var = (aa6) obj3;
                aa6Var.setLoading(((sca) obj2).R(aa6Var, (CharacterStyle) obj));
                return;
        }
    }

    public fv(Object obj, Object obj2, Object obj3, byte b) {
        this.d = b;
        this.g = obj;
        this.e = obj2;
        this.f = obj3;
    }
}

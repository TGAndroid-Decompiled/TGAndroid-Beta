package defpackage;

import android.text.style.CharacterStyle;
import android.view.View;
public final class ev extends e21 {
    public final byte d;
    public final Object e;
    public final Object f;
    public final Object g;

    public ev(mp5 mp5Var, kx kxVar, pd6 pd6Var) {
        this.d = (byte) 0;
        this.e = mp5Var;
        this.f = kxVar;
        this.g = pd6Var;
    }

    @Override
    public final void b() {
        switch (this.d) {
            case 0:
                mp5 mp5Var = (mp5) this.e;
                mp5Var.c.m(mp5Var.w, true);
                View view = mp5Var.s;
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
                    nm.i3(new mq1(((kv1) this.g).a, (byte) 9), 250L);
                    return;
                }
                return;
            case 2:
                if (!z) {
                    nm.i3(new kv7((od6) this.e, (byte) 1), 240L);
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
                pd6 pd6Var = (pd6) obj2;
                mp5 mp5Var = (mp5) obj3;
                mp5Var.getClass();
                ld6 ld6Var = mp5Var.c;
                kx kxVar = (kx) obj;
                if (kxVar != null) {
                    view = kxVar.b;
                } else {
                    view = null;
                }
                mp5Var.s = view;
                mje mjeVar = (mje) pd6Var.i;
                ld6Var.m(mp5Var.w, true);
                if (kxVar != null) {
                    mp5Var.w = ld6.j(kxVar.d, pd6Var.i, 0.0f);
                    int v0 = yle.v0(null, yle.we, false);
                    mp5Var.w.g(yle.q1(0.8f, v0), yle.q1(1.3f, v0), yle.q1(1.0f, v0), yle.q1(4.0f, v0));
                    mp5Var.w.x.setStrokeWidth(nm.O(1.25f));
                    ld6Var.b(mp5Var.w, kxVar);
                }
                View view2 = mp5Var.s;
                if (view2 != null) {
                    view2.invalidate();
                }
                super.d();
                return;
            case 1:
                yv1 yv1Var = ((kv1) obj2).a;
                yv1Var.Gc = ((dc7) obj3).j1();
                yv1Var.Hc = 0;
                yv1Var.Ic = null;
                ((pd2) obj).invalidate();
                return;
            default:
                od6 od6Var = (od6) obj3;
                od6Var.setLoading(((ov7) obj2).u(od6Var, (CharacterStyle) obj));
                return;
        }
    }

    public ev(Object obj, Object obj2, Object obj3, byte b) {
        this.d = b;
        this.g = obj;
        this.e = obj2;
        this.f = obj3;
    }
}

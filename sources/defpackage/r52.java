package defpackage;

import org.telegram.ui.ActionBar.a;
public final class r52 {
    public static final dn i = new dn("headerAlpha", (byte) 9);
    public final a a;
    public final bra b;
    public final ls9 c;
    public float d;
    public float e;
    public boolean f;
    public boolean g = true;
    public boolean h = true;

    public r52(a aVar, bra braVar, ls9 ls9Var) {
        this.a = aVar;
        this.b = braVar;
        this.c = ls9Var;
        a();
    }

    public final void a() {
        float f;
        float f2;
        int i2;
        boolean z = this.h;
        if (!z && this.g) {
            f = this.d;
        } else {
            f = 0.0f;
        }
        if (z && this.g) {
            f2 = Math.max(this.d, this.e);
        } else {
            f2 = 0.0f;
        }
        a aVar = this.a;
        aVar.setAlpha(f);
        int i3 = 4;
        if (f > 0.0f) {
            i2 = 0;
        } else {
            i2 = 4;
        }
        aVar.setVisibility(i2);
        bra braVar = this.b;
        braVar.setAlpha(f2);
        if (f2 > 0.0f) {
            i3 = 0;
        }
        braVar.setVisibility(i3);
    }

    public final void b(float f) {
        boolean z;
        float f2 = this.d;
        if (f2 != f) {
            this.d = f;
            a();
            x22 x22Var = (x22) this.c.b;
            float f3 = 0.0f;
            int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i2 == 0) {
                l22 l22Var = x22Var.I1;
                if (l22Var == null) {
                    l22Var = x22Var.H1;
                }
                x22Var.p1(l22Var);
            }
            boolean z2 = false;
            if (f2 < 0.5f) {
                z = true;
            } else {
                z = false;
            }
            if (f < 0.5f) {
                z2 = true;
            }
            if (z != z2 || i2 == 0) {
                x22Var.E(true);
            }
            g22 g22Var = x22Var.d;
            r12 r12Var = x22Var.M1;
            r12 r12Var2 = x22Var.B2;
            if (g22Var != null) {
                g22Var.invalidate();
            }
            if (r12Var != null && r12Var2 != null) {
                Object tag = r12Var.getTag();
                l22 l22Var2 = x22Var.H1;
                if (tag == null) {
                    if (l22Var2 == null || l22Var2.X()) {
                        r12Var2.setAlpha(1.0f - f);
                        r12Var2.setTranslationY(pl.M(44.0f) * f);
                    }
                    r12Var.setTranslationY(pl.M(48.0f) * f);
                } else if (l22Var2 == null) {
                    if (i2 == 0) {
                        f3 = 1.0f;
                    }
                    if (r12Var2.getAlpha() != f3) {
                        r12Var2.setAlpha(f3);
                    }
                }
            }
            q52 q52Var = x22Var.C1;
            if (q52Var != null && x22Var.H1 == q52Var) {
                q52Var.invalidate();
            }
        }
    }
}

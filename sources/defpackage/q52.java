package defpackage;

import org.telegram.ui.ActionBar.a;
public final class q52 {
    public static final dn i = new dn("headerAlpha", (byte) 9);
    public final a a;
    public final nsa b;
    public final qt9 c;
    public float d;
    public float e;
    public boolean f;
    public boolean g = true;
    public boolean h = true;

    public q52(a aVar, nsa nsaVar, qt9 qt9Var) {
        this.a = aVar;
        this.b = nsaVar;
        this.c = qt9Var;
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
        nsa nsaVar = this.b;
        nsaVar.setAlpha(f2);
        if (f2 > 0.0f) {
            i3 = 0;
        }
        nsaVar.setVisibility(i3);
    }

    public final void b(float f) {
        boolean z;
        float f2 = this.d;
        if (f2 != f) {
            this.d = f;
            a();
            w22 w22Var = (w22) this.c.b;
            float f3 = 0.0f;
            int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i2 == 0) {
                k22 k22Var = w22Var.I1;
                if (k22Var == null) {
                    k22Var = w22Var.H1;
                }
                w22Var.p1(k22Var);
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
                w22Var.E(true);
            }
            f22 f22Var = w22Var.d;
            q12 q12Var = w22Var.M1;
            q12 q12Var2 = w22Var.B2;
            if (f22Var != null) {
                f22Var.invalidate();
            }
            if (q12Var != null && q12Var2 != null) {
                Object tag = q12Var.getTag();
                k22 k22Var2 = w22Var.H1;
                if (tag == null) {
                    if (k22Var2 == null || k22Var2.X()) {
                        q12Var2.setAlpha(1.0f - f);
                        q12Var2.setTranslationY(pl.M(44.0f) * f);
                    }
                    q12Var.setTranslationY(pl.M(48.0f) * f);
                } else if (k22Var2 == null) {
                    if (i2 == 0) {
                        f3 = 1.0f;
                    }
                    if (q12Var2.getAlpha() != f3) {
                        q12Var2.setAlpha(f3);
                    }
                }
            }
            p52 p52Var = w22Var.C1;
            if (p52Var != null && w22Var.H1 == p52Var) {
                p52Var.invalidate();
            }
        }
    }
}

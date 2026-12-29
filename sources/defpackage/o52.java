package defpackage;

import org.telegram.ui.ActionBar.a;
public final class o52 {
    public static final bo i = new bo("headerAlpha", (byte) 9);
    public final a a;
    public final gva b;
    public final sw9 c;
    public float d;
    public float e;
    public boolean f;
    public boolean g = true;
    public boolean h = true;

    public o52(a aVar, gva gvaVar, sw9 sw9Var) {
        this.a = aVar;
        this.b = gvaVar;
        this.c = sw9Var;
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
        gva gvaVar = this.b;
        gvaVar.setAlpha(f2);
        if (f2 > 0.0f) {
            i3 = 0;
        }
        gvaVar.setVisibility(i3);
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
                k22 k22Var = w22Var.L1;
                if (k22Var == null) {
                    k22Var = w22Var.K1;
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
                w22Var.D(true);
            }
            g22 g22Var = w22Var.d;
            t12 t12Var = w22Var.P1;
            t12 t12Var2 = w22Var.E2;
            if (g22Var != null) {
                g22Var.invalidate();
            }
            if (t12Var != null && t12Var2 != null) {
                Object tag = t12Var.getTag();
                k22 k22Var2 = w22Var.K1;
                if (tag == null) {
                    if (k22Var2 == null || k22Var2.Y()) {
                        t12Var2.setAlpha(1.0f - f);
                        t12Var2.setTranslationY(nm.M(44.0f) * f);
                    }
                    t12Var.setTranslationY(nm.M(48.0f) * f);
                } else if (k22Var2 == null) {
                    if (i2 == 0) {
                        f3 = 1.0f;
                    }
                    if (t12Var2.getAlpha() != f3) {
                        t12Var2.setAlpha(f3);
                    }
                }
            }
            n52 n52Var = w22Var.F1;
            if (n52Var != null && w22Var.K1 == n52Var) {
                n52Var.invalidate();
            }
        }
    }
}

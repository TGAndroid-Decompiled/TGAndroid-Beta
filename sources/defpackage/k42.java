package defpackage;

import org.telegram.ui.ActionBar.a;
public final class k42 {
    public static final eo i = new eo("headerAlpha", (byte) 9);
    public final a a;
    public final poa b;
    public final dig c;
    public float d;
    public float e;
    public boolean f;
    public boolean g = true;
    public boolean h = true;

    public k42(a aVar, poa poaVar, dig digVar) {
        this.a = aVar;
        this.b = poaVar;
        this.c = digVar;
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
        poa poaVar = this.b;
        poaVar.setAlpha(f2);
        if (f2 > 0.0f) {
            i3 = 0;
        }
        poaVar.setVisibility(i3);
    }

    public final void b(float f) {
        boolean z;
        float f2 = this.d;
        if (f2 != f) {
            this.d = f;
            a();
            s12 s12Var = (s12) this.c.a;
            float f3 = 0.0f;
            int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i2 == 0) {
                g12 g12Var = s12Var.L1;
                if (g12Var == null) {
                    g12Var = s12Var.K1;
                }
                s12Var.p1(g12Var);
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
                s12Var.D(true);
            }
            c12 c12Var = s12Var.d;
            p02 p02Var = s12Var.P1;
            p02 p02Var2 = s12Var.E2;
            if (c12Var != null) {
                c12Var.invalidate();
            }
            if (p02Var != null && p02Var2 != null) {
                Object tag = p02Var.getTag();
                g12 g12Var2 = s12Var.K1;
                if (tag == null) {
                    if (g12Var2 == null || g12Var2.X()) {
                        p02Var2.setAlpha(1.0f - f);
                        p02Var2.setTranslationY(pm.M(44.0f) * f);
                    }
                    p02Var.setTranslationY(pm.M(48.0f) * f);
                } else if (g12Var2 == null) {
                    if (i2 == 0) {
                        f3 = 1.0f;
                    }
                    if (p02Var2.getAlpha() != f3) {
                        p02Var2.setAlpha(f3);
                    }
                }
            }
            j42 j42Var = s12Var.F1;
            if (j42Var != null && s12Var.K1 == j42Var) {
                j42Var.invalidate();
            }
        }
    }
}

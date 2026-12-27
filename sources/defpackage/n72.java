package defpackage;

import org.telegram.ui.ActionBar.a;
public final class n72 {
    public static final po i = new po("headerAlpha", (byte) 9);
    public final a a;
    public final n4b b;
    public final g4a c;
    public float d;
    public float e;
    public boolean f;
    public boolean g = true;
    public boolean h = true;

    public n72(a aVar, n4b n4bVar, g4a g4aVar) {
        this.a = aVar;
        this.b = n4bVar;
        this.c = g4aVar;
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
        n4b n4bVar = this.b;
        n4bVar.setAlpha(f2);
        if (f2 > 0.0f) {
            i3 = 0;
        }
        n4bVar.setVisibility(i3);
    }

    public final void b(float f) {
        boolean z;
        float f2 = this.d;
        if (f2 != f) {
            this.d = f;
            a();
            t42 t42Var = (t42) this.c.b;
            float f3 = 0.0f;
            int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i2 == 0) {
                h42 h42Var = t42Var.L1;
                if (h42Var == null) {
                    h42Var = t42Var.K1;
                }
                t42Var.p1(h42Var);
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
                t42Var.D(true);
            }
            c42 c42Var = t42Var.d;
            n32 n32Var = t42Var.P1;
            n32 n32Var2 = t42Var.E2;
            if (c42Var != null) {
                c42Var.invalidate();
            }
            if (n32Var != null && n32Var2 != null) {
                Object tag = n32Var.getTag();
                h42 h42Var2 = t42Var.K1;
                if (tag == null) {
                    if (h42Var2 == null || h42Var2.X()) {
                        n32Var2.setAlpha(1.0f - f);
                        n32Var2.setTranslationY(an.M(44.0f) * f);
                    }
                    n32Var.setTranslationY(an.M(48.0f) * f);
                } else if (h42Var2 == null) {
                    if (i2 == 0) {
                        f3 = 1.0f;
                    }
                    if (n32Var2.getAlpha() != f3) {
                        n32Var2.setAlpha(f3);
                    }
                }
            }
            m72 m72Var = t42Var.F1;
            if (m72Var != null && t42Var.K1 == m72Var) {
                m72Var.invalidate();
            }
        }
    }
}

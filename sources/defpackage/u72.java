package defpackage;

import org.telegram.ui.ActionBar.a;
public final class u72 {
    public static final ro i = new ro("headerAlpha", (byte) 9);
    public final a a;
    public final v4b b;
    public final n4a c;
    public float d;
    public float e;
    public boolean f;
    public boolean g = true;
    public boolean h = true;

    public u72(a aVar, v4b v4bVar, n4a n4aVar) {
        this.a = aVar;
        this.b = v4bVar;
        this.c = n4aVar;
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
        v4b v4bVar = this.b;
        v4bVar.setAlpha(f2);
        if (f2 > 0.0f) {
            i3 = 0;
        }
        v4bVar.setVisibility(i3);
    }

    public final void b(float f) {
        boolean z;
        float f2 = this.d;
        if (f2 != f) {
            this.d = f;
            a();
            a52 a52Var = (a52) this.c.b;
            float f3 = 0.0f;
            int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i2 == 0) {
                o42 o42Var = a52Var.L1;
                if (o42Var == null) {
                    o42Var = a52Var.K1;
                }
                a52Var.p1(o42Var);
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
                a52Var.E(true);
            }
            j42 j42Var = a52Var.d;
            u32 u32Var = a52Var.P1;
            u32 u32Var2 = a52Var.E2;
            if (j42Var != null) {
                j42Var.invalidate();
            }
            if (u32Var != null && u32Var2 != null) {
                Object tag = u32Var.getTag();
                o42 o42Var2 = a52Var.K1;
                if (tag == null) {
                    if (o42Var2 == null || o42Var2.X()) {
                        u32Var2.setAlpha(1.0f - f);
                        u32Var2.setTranslationY(cn.M(44.0f) * f);
                    }
                    u32Var.setTranslationY(cn.M(48.0f) * f);
                } else if (o42Var2 == null) {
                    if (i2 == 0) {
                        f3 = 1.0f;
                    }
                    if (u32Var2.getAlpha() != f3) {
                        u32Var2.setAlpha(f3);
                    }
                }
            }
            t72 t72Var = a52Var.F1;
            if (t72Var != null && a52Var.K1 == t72Var) {
                t72Var.invalidate();
            }
        }
    }
}

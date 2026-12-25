package defpackage;

import org.telegram.ui.ActionBar.a;
public final class s72 {
    public static final ro i = new ro("headerAlpha", (byte) 9);
    public final a a;
    public final v3b b;
    public final m3a c;
    public float d;
    public float e;
    public boolean f;
    public boolean g = true;
    public boolean h = true;

    public s72(a aVar, v3b v3bVar, m3a m3aVar) {
        this.a = aVar;
        this.b = v3bVar;
        this.c = m3aVar;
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
        v3b v3bVar = this.b;
        v3bVar.setAlpha(f2);
        if (f2 > 0.0f) {
            i3 = 0;
        }
        v3bVar.setVisibility(i3);
    }

    public final void b(float f) {
        boolean z;
        float f2 = this.d;
        if (f2 != f) {
            this.d = f;
            a();
            y42 y42Var = (y42) this.c.b;
            float f3 = 0.0f;
            int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i2 == 0) {
                m42 m42Var = y42Var.L1;
                if (m42Var == null) {
                    m42Var = y42Var.K1;
                }
                y42Var.p1(m42Var);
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
                y42Var.E(true);
            }
            h42 h42Var = y42Var.d;
            s32 s32Var = y42Var.P1;
            s32 s32Var2 = y42Var.E2;
            if (h42Var != null) {
                h42Var.invalidate();
            }
            if (s32Var != null && s32Var2 != null) {
                Object tag = s32Var.getTag();
                m42 m42Var2 = y42Var.K1;
                if (tag == null) {
                    if (m42Var2 == null || m42Var2.X()) {
                        s32Var2.setAlpha(1.0f - f);
                        s32Var2.setTranslationY(cn.M(44.0f) * f);
                    }
                    s32Var.setTranslationY(cn.M(48.0f) * f);
                } else if (m42Var2 == null) {
                    if (i2 == 0) {
                        f3 = 1.0f;
                    }
                    if (s32Var2.getAlpha() != f3) {
                        s32Var2.setAlpha(f3);
                    }
                }
            }
            r72 r72Var = y42Var.F1;
            if (r72Var != null && y42Var.K1 == r72Var) {
                r72Var.invalidate();
            }
        }
    }
}

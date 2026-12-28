package defpackage;

import org.telegram.ui.ActionBar.a;
public final class n52 {
    public static final bo i = new bo("headerAlpha", (byte) 9);
    public final a a;
    public final mta b;
    public final yu9 c;
    public float d;
    public float e;
    public boolean f;
    public boolean g = true;
    public boolean h = true;

    public n52(a aVar, mta mtaVar, yu9 yu9Var) {
        this.a = aVar;
        this.b = mtaVar;
        this.c = yu9Var;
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
        mta mtaVar = this.b;
        mtaVar.setAlpha(f2);
        if (f2 > 0.0f) {
            i3 = 0;
        }
        mtaVar.setVisibility(i3);
    }

    public final void b(float f) {
        boolean z;
        float f2 = this.d;
        if (f2 != f) {
            this.d = f;
            a();
            v22 v22Var = (v22) this.c.b;
            float f3 = 0.0f;
            int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i2 == 0) {
                j22 j22Var = v22Var.L1;
                if (j22Var == null) {
                    j22Var = v22Var.K1;
                }
                v22Var.p1(j22Var);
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
                v22Var.D(true);
            }
            f22 f22Var = v22Var.d;
            s12 s12Var = v22Var.P1;
            s12 s12Var2 = v22Var.E2;
            if (f22Var != null) {
                f22Var.invalidate();
            }
            if (s12Var != null && s12Var2 != null) {
                Object tag = s12Var.getTag();
                j22 j22Var2 = v22Var.K1;
                if (tag == null) {
                    if (j22Var2 == null || j22Var2.X()) {
                        s12Var2.setAlpha(1.0f - f);
                        s12Var2.setTranslationY(nm.M(44.0f) * f);
                    }
                    s12Var.setTranslationY(nm.M(48.0f) * f);
                } else if (j22Var2 == null) {
                    if (i2 == 0) {
                        f3 = 1.0f;
                    }
                    if (s12Var2.getAlpha() != f3) {
                        s12Var2.setAlpha(f3);
                    }
                }
            }
            m52 m52Var = v22Var.F1;
            if (m52Var != null && v22Var.K1 == m52Var) {
                m52Var.invalidate();
            }
        }
    }
}

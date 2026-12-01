package defpackage;

import org.telegram.ui.ActionBar.a;
public final class d52 {
    public static final pm i = new pm("headerAlpha", (byte) 9);
    public final a a;
    public final kqa b;
    public final tr9 c;
    public float d;
    public float e;
    public boolean f;
    public boolean g = true;
    public boolean h = true;

    public d52(a aVar, kqa kqaVar, tr9 tr9Var) {
        this.a = aVar;
        this.b = kqaVar;
        this.c = tr9Var;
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
        kqa kqaVar = this.b;
        kqaVar.setAlpha(f2);
        if (f2 > 0.0f) {
            i3 = 0;
        }
        kqaVar.setVisibility(i3);
    }

    public final void b(float f) {
        boolean z;
        float f2 = this.d;
        if (f2 != f) {
            this.d = f;
            a();
            j22 j22Var = (j22) this.c.b;
            float f3 = 0.0f;
            int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i2 == 0) {
                x12 x12Var = j22Var.I1;
                if (x12Var == null) {
                    x12Var = j22Var.H1;
                }
                j22Var.p1(x12Var);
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
                j22Var.F(true);
            }
            s12 s12Var = j22Var.d;
            d12 d12Var = j22Var.M1;
            d12 d12Var2 = j22Var.B2;
            if (s12Var != null) {
                s12Var.invalidate();
            }
            if (d12Var != null && d12Var2 != null) {
                Object tag = d12Var.getTag();
                x12 x12Var2 = j22Var.H1;
                if (tag == null) {
                    if (x12Var2 == null || x12Var2.X()) {
                        d12Var2.setAlpha(1.0f - f);
                        d12Var2.setTranslationY(gl.M(44.0f) * f);
                    }
                    d12Var.setTranslationY(gl.M(48.0f) * f);
                } else if (x12Var2 == null) {
                    if (i2 == 0) {
                        f3 = 1.0f;
                    }
                    if (d12Var2.getAlpha() != f3) {
                        d12Var2.setAlpha(f3);
                    }
                }
            }
            c52 c52Var = j22Var.C1;
            if (c52Var != null && j22Var.H1 == c52Var) {
                c52Var.invalidate();
            }
        }
    }
}

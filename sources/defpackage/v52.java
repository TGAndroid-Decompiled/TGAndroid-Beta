package defpackage;

import org.telegram.ui.ActionBar.a;
public final class v52 {
    public static final on i = new on("headerAlpha", (byte) 9);
    public final a a;
    public final qta b;
    public final ou9 c;
    public float d;
    public float e;
    public boolean f;
    public boolean g = true;
    public boolean h = true;

    public v52(a aVar, qta qtaVar, ou9 ou9Var) {
        this.a = aVar;
        this.b = qtaVar;
        this.c = ou9Var;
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
        qta qtaVar = this.b;
        qtaVar.setAlpha(f2);
        if (f2 > 0.0f) {
            i3 = 0;
        }
        qtaVar.setVisibility(i3);
    }

    public final void b(float f) {
        boolean z;
        float f2 = this.d;
        if (f2 != f) {
            this.d = f;
            a();
            b32 b32Var = (b32) this.c.b;
            float f3 = 0.0f;
            int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i2 == 0) {
                p22 p22Var = b32Var.I1;
                if (p22Var == null) {
                    p22Var = b32Var.H1;
                }
                b32Var.p1(p22Var);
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
                b32Var.E(true);
            }
            k22 k22Var = b32Var.d;
            v12 v12Var = b32Var.M1;
            v12 v12Var2 = b32Var.B2;
            if (k22Var != null) {
                k22Var.invalidate();
            }
            if (v12Var != null && v12Var2 != null) {
                Object tag = v12Var.getTag();
                p22 p22Var2 = b32Var.H1;
                if (tag == null) {
                    if (p22Var2 == null || p22Var2.X()) {
                        v12Var2.setAlpha(1.0f - f);
                        v12Var2.setTranslationY(am.M(44.0f) * f);
                    }
                    v12Var.setTranslationY(am.M(48.0f) * f);
                } else if (p22Var2 == null) {
                    if (i2 == 0) {
                        f3 = 1.0f;
                    }
                    if (v12Var2.getAlpha() != f3) {
                        v12Var2.setAlpha(f3);
                    }
                }
            }
            u52 u52Var = b32Var.C1;
            if (u52Var != null && b32Var.H1 == u52Var) {
                u52Var.invalidate();
            }
        }
    }
}

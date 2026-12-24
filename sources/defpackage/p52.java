package defpackage;

import org.telegram.ui.ActionBar.a;
public final class p52 {
    public static final pn i = new pn("headerAlpha", (byte) 9);
    public final a a;
    public final dxa b;
    public final vx9 c;
    public float d;
    public float e;
    public boolean f;
    public boolean g = true;
    public boolean h = true;

    public p52(a aVar, dxa dxaVar, vx9 vx9Var) {
        this.a = aVar;
        this.b = dxaVar;
        this.c = vx9Var;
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
        dxa dxaVar = this.b;
        dxaVar.setAlpha(f2);
        if (f2 > 0.0f) {
            i3 = 0;
        }
        dxaVar.setVisibility(i3);
    }

    public final void b(float f) {
        boolean z;
        float f2 = this.d;
        if (f2 != f) {
            this.d = f;
            a();
            u22 u22Var = (u22) this.c.b;
            float f3 = 0.0f;
            int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i2 == 0) {
                i22 i22Var = u22Var.I1;
                if (i22Var == null) {
                    i22Var = u22Var.H1;
                }
                u22Var.p1(i22Var);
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
                u22Var.E(true);
            }
            d22 d22Var = u22Var.d;
            o12 o12Var = u22Var.M1;
            o12 o12Var2 = u22Var.B2;
            if (d22Var != null) {
                d22Var.invalidate();
            }
            if (o12Var != null && o12Var2 != null) {
                Object tag = o12Var.getTag();
                i22 i22Var2 = u22Var.H1;
                if (tag == null) {
                    if (i22Var2 == null || i22Var2.X()) {
                        o12Var2.setAlpha(1.0f - f);
                        o12Var2.setTranslationY(bm.M(44.0f) * f);
                    }
                    o12Var.setTranslationY(bm.M(48.0f) * f);
                } else if (i22Var2 == null) {
                    if (i2 == 0) {
                        f3 = 1.0f;
                    }
                    if (o12Var2.getAlpha() != f3) {
                        o12Var2.setAlpha(f3);
                    }
                }
            }
            o52 o52Var = u22Var.C1;
            if (o52Var != null && u22Var.H1 == o52Var) {
                o52Var.invalidate();
            }
        }
    }
}

package defpackage;
public final class a22 extends hb {
    public final b22 x;

    public a22(b22 b22Var, b22 b22Var2) {
        super(b22Var2);
        this.x = b22Var;
    }

    @Override
    public final boolean b() {
        t34 t34Var;
        o22 o22Var = this.x.r0;
        if ((!o22Var.J || o22Var.r2) && o22Var.p3) {
            g22 g22Var = o22Var.v2;
            if (g22Var == o22Var.g2 || g22Var == o22Var.h2 || o22Var.V0().m()) {
                g22 g22Var2 = o22Var.v2;
                d82 d82Var = o22Var.g2;
                if (g22Var2 != d82Var || ((t34Var = d82Var.F) != null && t34Var.getVisibility() == 0)) {
                    g22 g22Var3 = o22Var.v2;
                    d82 d82Var2 = o22Var.h2;
                    if (g22Var3 == d82Var2) {
                        t34 t34Var2 = d82Var2.F;
                        if (t34Var2 != null && t34Var2.getVisibility() == 0) {
                            return false;
                        }
                        return true;
                    }
                } else {
                    return true;
                }
            } else {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void e(float f, float f2, boolean z) {
        float f3;
        b22 b22Var = this.x;
        o22 o22Var = b22Var.r0;
        o22Var.i4 = f;
        float f4 = o22Var.a4;
        float f5 = 0.0f;
        if (f4 > 0.0f) {
            if (o22Var.v2 == o22Var.q2 && !z) {
                f3 = f2;
            } else {
                f3 = 1.0f - f2;
            }
            f = te4.A(f4, o22Var.b4, f3, f);
            o22Var.i4 = f;
        }
        o22Var.U2.setTranslationY(f);
        o22Var.X2.setTranslationY(o22Var.i4);
        r7 r7Var = o22Var.b3;
        if (r7Var != null) {
            r7Var.setTranslationY(o22Var.i4);
        }
        r7 r7Var2 = o22Var.Z2;
        if (r7Var2 != null) {
            r7Var2.setTranslationY(o22Var.X2.getTranslationY());
        }
        ei5 ei5Var = o22Var.a3;
        if (ei5Var != null) {
            ei5Var.setTranslationY(o22Var.X2.getTranslationY());
        }
        o22Var.c3.setTranslationY(o22Var.i4);
        o22Var.L1(0);
        if (o22Var.v2 != o22Var.q2) {
            f5 = o22Var.i4;
        }
        o22Var.F0 = f5;
        o22Var.c.invalidate();
        b22Var.invalidate();
        o22Var.A2.invalidate();
        o22Var.F1();
        g22 g22Var = o22Var.v2;
        if (g22Var != null) {
            g22Var.n(o22Var.i4, f2);
        }
    }

    @Override
    public final void f() {
        int i;
        o22 o22Var = this.x.r0;
        o22Var.I1(o22Var.v2, 0);
        o22Var.Z3 = o22Var.Y3[0];
        o22Var.v2.y();
        if ((o22Var.v2 instanceof k32) && !o22Var.A3) {
            if (o22Var.d) {
                i = hm.L(84.0f);
            } else {
                i = 0;
            }
            for (int i2 = 0; i2 < o22Var.u2.size(); i2++) {
                ((k32) o22Var.u2.valueAt(i2)).setMeasureOffsetY(i);
            }
        }
    }

    @Override
    public final void g(int i, boolean z) {
        int i2;
        b22 b22Var = this.x;
        o22 o22Var = b22Var.r0;
        int i3 = o22Var.Z3;
        if (i3 > 0 && i3 != (i2 = o22Var.Y3[0]) && (z || o22Var.v2 == o22Var.q2)) {
            o22Var.a4 = i3;
            o22Var.b4 = i2;
        } else {
            o22Var.a4 = -1.0f;
        }
        b22Var.invalidate();
        if ((o22Var.v2 instanceof k32) && !o22Var.A3) {
            l12 l12Var = o22Var.u3;
            if (z) {
                l12Var.setVisibility(8);
            } else {
                l12Var.setVisibility(0);
            }
        }
        o22Var.v2.z(i, z);
    }
}

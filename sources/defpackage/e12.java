package defpackage;
public final class e12 extends gb {
    public final f12 x;

    public e12(f12 f12Var, f12 f12Var2) {
        super(f12Var2);
        this.x = f12Var;
    }

    @Override
    public final boolean b() {
        x24 x24Var;
        s12 s12Var = this.x.l0;
        if ((!s12Var.J || s12Var.r2) && s12Var.p3) {
            k12 k12Var = s12Var.v2;
            if (k12Var == s12Var.g2 || k12Var == s12Var.h2 || s12Var.V0().m()) {
                k12 k12Var2 = s12Var.v2;
                g72 g72Var = s12Var.g2;
                if (k12Var2 != g72Var || ((x24Var = g72Var.F) != null && x24Var.getVisibility() == 0)) {
                    k12 k12Var3 = s12Var.v2;
                    g72 g72Var2 = s12Var.h2;
                    if (k12Var3 == g72Var2) {
                        x24 x24Var2 = g72Var2.F;
                        if (x24Var2 != null && x24Var2.getVisibility() == 0) {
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
        f12 f12Var = this.x;
        s12 s12Var = f12Var.l0;
        s12Var.i4 = f;
        float f4 = s12Var.a4;
        float f5 = 0.0f;
        if (f4 > 0.0f) {
            if (s12Var.v2 == s12Var.q2 && !z) {
                f3 = f2;
            } else {
                f3 = 1.0f - f2;
            }
            f = me4.A(f4, s12Var.b4, f3, f);
            s12Var.i4 = f;
        }
        s12Var.U2.setTranslationY(f);
        s12Var.X2.setTranslationY(s12Var.i4);
        r7 r7Var = s12Var.b3;
        if (r7Var != null) {
            r7Var.setTranslationY(s12Var.i4);
        }
        r7 r7Var2 = s12Var.Z2;
        if (r7Var2 != null) {
            r7Var2.setTranslationY(s12Var.X2.getTranslationY());
        }
        jh5 jh5Var = s12Var.a3;
        if (jh5Var != null) {
            jh5Var.setTranslationY(s12Var.X2.getTranslationY());
        }
        s12Var.c3.setTranslationY(s12Var.i4);
        s12Var.L1(0);
        if (s12Var.v2 != s12Var.q2) {
            f5 = s12Var.i4;
        }
        s12Var.F0 = f5;
        s12Var.c.invalidate();
        f12Var.invalidate();
        s12Var.A2.invalidate();
        s12Var.F1();
        k12 k12Var = s12Var.v2;
        if (k12Var != null) {
            k12Var.n(s12Var.i4, f2);
        }
    }

    @Override
    public final void f() {
        int i;
        s12 s12Var = this.x.l0;
        s12Var.I1(s12Var.v2, 0);
        s12Var.Z3 = s12Var.Y3[0];
        s12Var.v2.z();
        if ((s12Var.v2 instanceof o22) && !s12Var.A3) {
            if (s12Var.d) {
                i = gl.M(84.0f);
            } else {
                i = 0;
            }
            for (int i2 = 0; i2 < s12Var.u2.size(); i2++) {
                ((o22) s12Var.u2.valueAt(i2)).setMeasureOffsetY(i);
            }
        }
    }

    @Override
    public final void g(int i, boolean z) {
        int i2;
        f12 f12Var = this.x;
        s12 s12Var = f12Var.l0;
        int i3 = s12Var.Z3;
        if (i3 > 0 && i3 != (i2 = s12Var.Y3[0]) && (z || s12Var.v2 == s12Var.q2)) {
            s12Var.a4 = i3;
            s12Var.b4 = i2;
        } else {
            s12Var.a4 = -1.0f;
        }
        f12Var.invalidate();
        if ((s12Var.v2 instanceof o22) && !s12Var.A3) {
            p02 p02Var = s12Var.u3;
            if (z) {
                p02Var.setVisibility(8);
            } else {
                p02Var.setVisibility(0);
            }
        }
        s12Var.v2.A(i, z);
    }
}

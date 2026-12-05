package defpackage;
public final class od5 implements sa4 {
    public final ta4 a;
    public final ta4 b;
    public final dn0 c;
    public final dn0 d;
    public final cuc e;
    public final xc5 f;
    public boolean h;

    public od5(cuc cucVar, xc5 xc5Var) {
        j63 j63Var = j63.h;
        this.a = new ta4(1, this, j63Var, 350L);
        this.b = new ta4(2, this, j63Var, 350L);
        this.c = new dn0(0, this, j63Var, 350L, true);
        this.d = new dn0(3, this, j63Var, 350L, true);
        this.h = true;
        this.e = cucVar;
        this.f = xc5Var;
    }

    @Override
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        int i2;
        cuc cucVar = this.e;
        if (i == 1) {
            cucVar.setTranslationX(this.a.f);
        }
        if (i == 2) {
            cucVar.setTranslationY(this.b.f);
        }
        dn0 dn0Var = this.d;
        dn0 dn0Var2 = this.c;
        if (i == 0) {
            cucVar.setAlpha(pl.T1(0.5f, 1.0f, dn0Var.e) * dn0Var2.e);
            cucVar.setScaleX(pl.T1(0.3f, 1.0f, f));
            cucVar.setScaleY(pl.T1(0.3f, 1.0f, f));
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            cucVar.setVisibility(i2);
        }
        if (i == 3) {
            cucVar.setAlpha(pl.T1(0.5f, 1.0f, dn0Var.e) * dn0Var2.e);
        }
        xc5 xc5Var = this.f;
        if (xc5Var != null) {
            xc5Var.run();
        }
    }

    @Override
    public final void J(float f, int i) {
    }
}

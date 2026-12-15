package defpackage;
public final class vf5 implements pb4 {
    public final qb4 a;
    public final qb4 b;
    public final on0 c;
    public final on0 d;
    public final twc e;
    public final wb5 f;
    public boolean h;

    public vf5(twc twcVar, wb5 wb5Var) {
        f73 f73Var = f73.h;
        this.a = new qb4(1, this, f73Var, 350L);
        this.b = new qb4(2, this, f73Var, 350L);
        this.c = new on0(0, this, f73Var, 350L, true);
        this.d = new on0(3, this, f73Var, 350L, true);
        this.h = true;
        this.e = twcVar;
        this.f = wb5Var;
    }

    @Override
    public final void u(int i, float f, float f2, qb4 qb4Var) {
        int i2;
        twc twcVar = this.e;
        if (i == 1) {
            twcVar.setTranslationX(this.a.f);
        }
        if (i == 2) {
            twcVar.setTranslationY(this.b.f);
        }
        on0 on0Var = this.d;
        on0 on0Var2 = this.c;
        if (i == 0) {
            twcVar.setAlpha(bm.U1(0.5f, 1.0f, on0Var.e) * on0Var2.e);
            twcVar.setScaleX(bm.U1(0.3f, 1.0f, f));
            twcVar.setScaleY(bm.U1(0.3f, 1.0f, f));
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            twcVar.setVisibility(i2);
        }
        if (i == 3) {
            twcVar.setAlpha(bm.U1(0.5f, 1.0f, on0Var.e) * on0Var2.e);
        }
        wb5 wb5Var = this.f;
        if (wb5Var != null) {
            wb5Var.run();
        }
    }

    @Override
    public final void E(float f, int i) {
    }
}

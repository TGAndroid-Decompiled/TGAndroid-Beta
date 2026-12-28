package defpackage;
public final class ng5 implements kc4 {
    public final lc4 a;
    public final lc4 b;
    public final fo0 c;
    public final fo0 d;
    public final mjf e;
    public final r45 f;
    public boolean h;

    public ng5(mjf mjfVar, r45 r45Var) {
        h63 h63Var = h63.h;
        this.a = new lc4(1, this, h63Var, 350L);
        this.b = new lc4(2, this, h63Var, 350L);
        this.c = new fo0(0, this, h63Var, 350L, true);
        this.d = new fo0(3, this, h63Var, 350L, true);
        this.h = true;
        this.e = mjfVar;
        this.f = r45Var;
    }

    @Override
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        int i2;
        mjf mjfVar = this.e;
        if (i == 1) {
            mjfVar.setTranslationX(this.a.f);
        }
        if (i == 2) {
            mjfVar.setTranslationY(this.b.f);
        }
        fo0 fo0Var = this.d;
        fo0 fo0Var2 = this.c;
        if (i == 0) {
            mjfVar.setAlpha(nm.V1(0.5f, 1.0f, fo0Var.e) * fo0Var2.e);
            mjfVar.setScaleX(nm.V1(0.3f, 1.0f, f));
            mjfVar.setScaleY(nm.V1(0.3f, 1.0f, f));
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            mjfVar.setVisibility(i2);
        }
        if (i == 3) {
            mjfVar.setAlpha(nm.V1(0.5f, 1.0f, fo0Var.e) * fo0Var2.e);
        }
        r45 r45Var = this.f;
        if (r45Var != null) {
            r45Var.run();
        }
    }

    @Override
    public final void a0(float f, int i) {
    }
}

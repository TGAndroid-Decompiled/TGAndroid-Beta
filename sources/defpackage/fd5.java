package defpackage;
public final class fd5 implements ta4 {
    public final ua4 a;
    public final ua4 b;
    public final cn0 c;
    public final cn0 d;
    public final nsc e;
    public final rc5 f;
    public boolean h;

    public fd5(nsc nscVar, rc5 rc5Var) {
        j63 j63Var = j63.h;
        this.a = new ua4(1, this, j63Var, 350L);
        this.b = new ua4(2, this, j63Var, 350L);
        this.c = new cn0(0, this, j63Var, 350L, true);
        this.d = new cn0(3, this, j63Var, 350L, true);
        this.h = true;
        this.e = nscVar;
        this.f = rc5Var;
    }

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        int i2;
        nsc nscVar = this.e;
        if (i == 1) {
            nscVar.setTranslationX(this.a.f);
        }
        if (i == 2) {
            nscVar.setTranslationY(this.b.f);
        }
        cn0 cn0Var = this.d;
        cn0 cn0Var2 = this.c;
        if (i == 0) {
            nscVar.setAlpha(ol.S1(0.5f, 1.0f, cn0Var.e) * cn0Var2.e);
            nscVar.setScaleX(ol.S1(0.3f, 1.0f, f));
            nscVar.setScaleY(ol.S1(0.3f, 1.0f, f));
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            nscVar.setVisibility(i2);
        }
        if (i == 3) {
            nscVar.setAlpha(ol.S1(0.5f, 1.0f, cn0Var.e) * cn0Var2.e);
        }
        rc5 rc5Var = this.f;
        if (rc5Var != null) {
            rc5Var.run();
        }
    }

    @Override
    public final void G(float f, int i) {
    }
}

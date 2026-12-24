package defpackage;
public final class kg5 implements nb4 {
    public final ob4 a;
    public final ob4 b;
    public final mn0 c;
    public final mn0 d;
    public final f0d e;
    public final ya5 f;
    public boolean h;

    public kg5(f0d f0dVar, ya5 ya5Var) {
        a73 a73Var = a73.h;
        this.a = new ob4(1, this, a73Var, 350L);
        this.b = new ob4(2, this, a73Var, 350L);
        this.c = new mn0(0, this, a73Var, 350L, true);
        this.d = new mn0(3, this, a73Var, 350L, true);
        this.h = true;
        this.e = f0dVar;
        this.f = ya5Var;
    }

    @Override
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        int i2;
        f0d f0dVar = this.e;
        if (i == 1) {
            f0dVar.setTranslationX(this.a.f);
        }
        if (i == 2) {
            f0dVar.setTranslationY(this.b.f);
        }
        mn0 mn0Var = this.d;
        mn0 mn0Var2 = this.c;
        if (i == 0) {
            f0dVar.setAlpha(bm.V1(0.5f, 1.0f, mn0Var.e) * mn0Var2.e);
            f0dVar.setScaleX(bm.V1(0.3f, 1.0f, f));
            f0dVar.setScaleY(bm.V1(0.3f, 1.0f, f));
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            f0dVar.setVisibility(i2);
        }
        if (i == 3) {
            f0dVar.setAlpha(bm.V1(0.5f, 1.0f, mn0Var.e) * mn0Var2.e);
        }
        ya5 ya5Var = this.f;
        if (ya5Var != null) {
            ya5Var.run();
        }
    }

    @Override
    public final void o0(float f, int i) {
    }
}

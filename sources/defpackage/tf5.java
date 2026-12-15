package defpackage;
public final class tf5 implements nb4 {
    public final ob4 a;
    public final ob4 b;
    public final on0 c;
    public final on0 d;
    public final lwc e;
    public final ub5 f;
    public boolean h;

    public tf5(lwc lwcVar, ub5 ub5Var) {
        f73 f73Var = f73.h;
        this.a = new ob4(1, this, f73Var, 350L);
        this.b = new ob4(2, this, f73Var, 350L);
        this.c = new on0(0, this, f73Var, 350L, true);
        this.d = new on0(3, this, f73Var, 350L, true);
        this.h = true;
        this.e = lwcVar;
        this.f = ub5Var;
    }

    @Override
    public final void w(int i, float f, float f2, ob4 ob4Var) {
        int i2;
        lwc lwcVar = this.e;
        if (i == 1) {
            lwcVar.setTranslationX(this.a.f);
        }
        if (i == 2) {
            lwcVar.setTranslationY(this.b.f);
        }
        on0 on0Var = this.d;
        on0 on0Var2 = this.c;
        if (i == 0) {
            lwcVar.setAlpha(bm.U1(0.5f, 1.0f, on0Var.e) * on0Var2.e);
            lwcVar.setScaleX(bm.U1(0.3f, 1.0f, f));
            lwcVar.setScaleY(bm.U1(0.3f, 1.0f, f));
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            lwcVar.setVisibility(i2);
        }
        if (i == 3) {
            lwcVar.setAlpha(bm.U1(0.5f, 1.0f, on0Var.e) * on0Var2.e);
        }
        ub5 ub5Var = this.f;
        if (ub5Var != null) {
            ub5Var.run();
        }
    }

    @Override
    public final void F(float f, int i) {
    }
}

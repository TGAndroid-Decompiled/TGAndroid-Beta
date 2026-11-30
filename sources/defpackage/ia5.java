package defpackage;
public final class ia5 implements b94 {
    public final c94 a;
    public final c94 b;
    public final fm0 c;
    public final fm0 d;
    public final dpc e;
    public final lm4 f;
    public boolean h;

    public ia5(dpc dpcVar, lm4 lm4Var) {
        t43 t43Var = t43.h;
        this.a = new c94(1, this, t43Var, 350L);
        this.b = new c94(2, this, t43Var, 350L);
        this.c = new fm0(0, this, t43Var, 350L, true);
        this.d = new fm0(3, this, t43Var, 350L, true);
        this.h = true;
        this.e = dpcVar;
        this.f = lm4Var;
    }

    @Override
    public final void t(int i, float f, float f2, c94 c94Var) {
        int i2;
        dpc dpcVar = this.e;
        if (i == 1) {
            dpcVar.setTranslationX(this.a.f);
        }
        if (i == 2) {
            dpcVar.setTranslationY(this.b.f);
        }
        fm0 fm0Var = this.d;
        fm0 fm0Var2 = this.c;
        if (i == 0) {
            dpcVar.setAlpha(gl.S1(0.5f, 1.0f, fm0Var.e) * fm0Var2.e);
            dpcVar.setScaleX(gl.S1(0.3f, 1.0f, f));
            dpcVar.setScaleY(gl.S1(0.3f, 1.0f, f));
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            dpcVar.setVisibility(i2);
        }
        if (i == 3) {
            dpcVar.setAlpha(gl.S1(0.5f, 1.0f, fm0Var.e) * fm0Var2.e);
        }
        lm4 lm4Var = this.f;
        if (lm4Var != null) {
            lm4Var.run();
        }
    }

    @Override
    public final void v0(float f, int i) {
    }
}

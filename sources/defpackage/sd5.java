package defpackage;
public final class sd5 implements ka4 {
    public final la4 a;
    public final la4 b;
    public final zn0 c;
    public final zn0 d;
    public final kvf e;
    public final u65 f;
    public boolean h;

    public sd5(kvf kvfVar, u65 u65Var) {
        t43 t43Var = t43.h;
        this.a = new la4(1, this, t43Var, 350L);
        this.b = new la4(2, this, t43Var, 350L);
        this.c = new zn0(0, this, t43Var, 350L, true);
        this.d = new zn0(3, this, t43Var, 350L, true);
        this.h = true;
        this.e = kvfVar;
        this.f = u65Var;
    }

    @Override
    public final void Q(int i, float f, float f2, la4 la4Var) {
        int i2;
        kvf kvfVar = this.e;
        if (i == 1) {
            kvfVar.setTranslationX(this.a.f);
        }
        if (i == 2) {
            kvfVar.setTranslationY(this.b.f);
        }
        zn0 zn0Var = this.d;
        zn0 zn0Var2 = this.c;
        if (i == 0) {
            kvfVar.setAlpha(pm.V1(0.5f, 1.0f, zn0Var.e) * zn0Var2.e);
            kvfVar.setScaleX(pm.V1(0.3f, 1.0f, f));
            kvfVar.setScaleY(pm.V1(0.3f, 1.0f, f));
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            kvfVar.setVisibility(i2);
        }
        if (i == 3) {
            kvfVar.setAlpha(pm.V1(0.5f, 1.0f, zn0Var.e) * zn0Var2.e);
        }
        u65 u65Var = this.f;
        if (u65Var != null) {
            u65Var.run();
        }
    }

    @Override
    public final void G0(float f, int i) {
    }
}

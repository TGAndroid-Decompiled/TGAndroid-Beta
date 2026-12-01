package defpackage;
public final class kc5 implements y94 {
    public final z94 a;
    public final z94 b;
    public final qm0 c;
    public final qm0 d;
    public final nrc e;
    public final tb5 f;
    public boolean h;

    public kc5(nrc nrcVar, tb5 tb5Var) {
        q53 q53Var = q53.h;
        this.a = new z94(1, this, q53Var, 350L);
        this.b = new z94(2, this, q53Var, 350L);
        this.c = new qm0(0, this, q53Var, 350L, true);
        this.d = new qm0(3, this, q53Var, 350L, true);
        this.h = true;
        this.e = nrcVar;
        this.f = tb5Var;
    }

    @Override
    public final void v(int i, float f, float f2, z94 z94Var) {
        int i2;
        nrc nrcVar = this.e;
        if (i == 1) {
            nrcVar.setTranslationX(this.a.f);
        }
        if (i == 2) {
            nrcVar.setTranslationY(this.b.f);
        }
        qm0 qm0Var = this.d;
        qm0 qm0Var2 = this.c;
        if (i == 0) {
            nrcVar.setAlpha(gl.S1(0.5f, 1.0f, qm0Var.e) * qm0Var2.e);
            nrcVar.setScaleX(gl.S1(0.3f, 1.0f, f));
            nrcVar.setScaleY(gl.S1(0.3f, 1.0f, f));
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            nrcVar.setVisibility(i2);
        }
        if (i == 3) {
            nrcVar.setAlpha(gl.S1(0.5f, 1.0f, qm0Var.e) * qm0Var2.e);
        }
        tb5 tb5Var = this.f;
        if (tb5Var != null) {
            tb5Var.run();
        }
    }

    @Override
    public final void D(float f, int i) {
    }
}

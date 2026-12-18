package defpackage;
public final class sk5 implements df4 {
    public final ef4 a;
    public final ef4 b;
    public final fo0 c;
    public final fo0 d;
    public final h7d e;
    public final ff5 f;
    public boolean h;

    public sk5(h7d h7dVar, ff5 ff5Var) {
        i83 i83Var = i83.h;
        this.a = new ef4(1, this, i83Var, 350L);
        this.b = new ef4(2, this, i83Var, 350L);
        this.c = new fo0(0, this, i83Var, 350L, true);
        this.d = new fo0(3, this, i83Var, 350L, true);
        this.h = true;
        this.e = h7dVar;
        this.f = ff5Var;
    }

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        int i2;
        h7d h7dVar = this.e;
        if (i == 1) {
            h7dVar.setTranslationX(this.a.f);
        }
        if (i == 2) {
            h7dVar.setTranslationY(this.b.f);
        }
        fo0 fo0Var = this.d;
        fo0 fo0Var2 = this.c;
        if (i == 0) {
            h7dVar.setAlpha(cm.U1(0.5f, 1.0f, fo0Var.e) * fo0Var2.e);
            h7dVar.setScaleX(cm.U1(0.3f, 1.0f, f));
            h7dVar.setScaleY(cm.U1(0.3f, 1.0f, f));
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            h7dVar.setVisibility(i2);
        }
        if (i == 3) {
            h7dVar.setAlpha(cm.U1(0.5f, 1.0f, fo0Var.e) * fo0Var2.e);
        }
        ff5 ff5Var = this.f;
        if (ff5Var != null) {
            ff5Var.run();
        }
    }

    @Override
    public final void z0(float f, int i) {
    }
}

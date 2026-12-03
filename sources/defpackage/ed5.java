package defpackage;
public final class ed5 implements sa4 {
    public final ta4 a;
    public final ta4 b;
    public final cn0 c;
    public final cn0 d;
    public final msc e;
    public final qc5 f;
    public boolean h;

    public ed5(msc mscVar, qc5 qc5Var) {
        j63 j63Var = j63.h;
        this.a = new ta4(1, this, j63Var, 350L);
        this.b = new ta4(2, this, j63Var, 350L);
        this.c = new cn0(0, this, j63Var, 350L, true);
        this.d = new cn0(3, this, j63Var, 350L, true);
        this.h = true;
        this.e = mscVar;
        this.f = qc5Var;
    }

    @Override
    public final void D(int i, float f, float f2, ta4 ta4Var) {
        int i2;
        msc mscVar = this.e;
        if (i == 1) {
            mscVar.setTranslationX(this.a.f);
        }
        if (i == 2) {
            mscVar.setTranslationY(this.b.f);
        }
        cn0 cn0Var = this.d;
        cn0 cn0Var2 = this.c;
        if (i == 0) {
            mscVar.setAlpha(ol.S1(0.5f, 1.0f, cn0Var.e) * cn0Var2.e);
            mscVar.setScaleX(ol.S1(0.3f, 1.0f, f));
            mscVar.setScaleY(ol.S1(0.3f, 1.0f, f));
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            mscVar.setVisibility(i2);
        }
        if (i == 3) {
            mscVar.setAlpha(ol.S1(0.5f, 1.0f, cn0Var.e) * cn0Var2.e);
        }
        qc5 qc5Var = this.f;
        if (qc5Var != null) {
            qc5Var.run();
        }
    }

    @Override
    public final void G(float f, int i) {
    }
}

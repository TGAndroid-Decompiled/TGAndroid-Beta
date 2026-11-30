package defpackage;
public final class mb5 implements d94 {
    public final e94 a;
    public final e94 b;
    public final fm0 c;
    public final fm0 d;
    public final nqc e;
    public final qm4 f;
    public boolean h;

    public mb5(nqc nqcVar, qm4 qm4Var) {
        v43 v43Var = v43.h;
        this.a = new e94(1, this, v43Var, 350L);
        this.b = new e94(2, this, v43Var, 350L);
        this.c = new fm0(0, this, v43Var, 350L, true);
        this.d = new fm0(3, this, v43Var, 350L, true);
        this.h = true;
        this.e = nqcVar;
        this.f = qm4Var;
    }

    @Override
    public final void B(int i, float f, float f2, e94 e94Var) {
        int i2;
        nqc nqcVar = this.e;
        if (i == 1) {
            nqcVar.setTranslationX(this.a.f);
        }
        if (i == 2) {
            nqcVar.setTranslationY(this.b.f);
        }
        fm0 fm0Var = this.d;
        fm0 fm0Var2 = this.c;
        if (i == 0) {
            nqcVar.setAlpha(hl.S1(0.5f, 1.0f, fm0Var.e) * fm0Var2.e);
            nqcVar.setScaleX(hl.S1(0.3f, 1.0f, f));
            nqcVar.setScaleY(hl.S1(0.3f, 1.0f, f));
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            nqcVar.setVisibility(i2);
        }
        if (i == 3) {
            nqcVar.setAlpha(hl.S1(0.5f, 1.0f, fm0Var.e) * fm0Var2.e);
        }
        qm4 qm4Var = this.f;
        if (qm4Var != null) {
            qm4Var.run();
        }
    }

    @Override
    public final void X(float f, int i) {
    }
}

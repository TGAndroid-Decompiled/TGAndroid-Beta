package defpackage;
public final class kc1 implements ey3 {
    public final byte a;
    public final qc1 b;

    public kc1(qc1 qc1Var, byte b) {
        this.a = b;
        this.b = qc1Var;
    }

    @Override
    public final void a(j7b j7bVar, float f, float f2) {
        float f3;
        byte b = this.a;
        qc1 qc1Var = this.b;
        switch (b) {
            case 0:
                if (qc1Var.S) {
                    f3 = f / 500.0f;
                } else {
                    f3 = 1.0f - (f / 500.0f);
                }
                qc1Var.g0 = f3;
                qc1Var.fragmentView.invalidate();
                return;
            default:
                qc1Var.J = f / 500.0f;
                qc1Var.fragmentView.invalidate();
                return;
        }
    }
}

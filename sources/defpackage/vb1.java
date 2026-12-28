package defpackage;
public final class vb1 implements fw3 {
    public final byte a;
    public final bc1 b;

    public vb1(bc1 bc1Var, byte b) {
        this.a = b;
        this.b = bc1Var;
    }

    @Override
    public final void a(xxa xxaVar, float f, float f2) {
        float f3;
        byte b = this.a;
        bc1 bc1Var = this.b;
        switch (b) {
            case 0:
                if (bc1Var.S) {
                    f3 = f / 500.0f;
                } else {
                    f3 = 1.0f - (f / 500.0f);
                }
                bc1Var.g0 = f3;
                bc1Var.fragmentView.invalidate();
                return;
            default:
                bc1Var.J = f / 500.0f;
                bc1Var.fragmentView.invalidate();
                return;
        }
    }
}

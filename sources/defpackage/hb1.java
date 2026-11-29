package defpackage;
public final class hb1 implements zt3 {
    public final byte a;
    public final nb1 b;

    public hb1(nb1 nb1Var, byte b) {
        this.a = b;
        this.b = nb1Var;
    }

    @Override
    public final void a(qsa qsaVar, float f, float f2) {
        float f3;
        byte b = this.a;
        nb1 nb1Var = this.b;
        switch (b) {
            case 0:
                if (nb1Var.P) {
                    f3 = f / 500.0f;
                } else {
                    f3 = 1.0f - (f / 500.0f);
                }
                nb1Var.d0 = f3;
                nb1Var.fragmentView.invalidate();
                return;
            default:
                nb1Var.G = f / 500.0f;
                nb1Var.fragmentView.invalidate();
                return;
        }
    }
}

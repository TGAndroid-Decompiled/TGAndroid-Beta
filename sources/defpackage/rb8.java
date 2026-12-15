package defpackage;
public final class rb8 implements qmc {
    public final byte a;
    public final uc8 b;

    public rb8(uc8 uc8Var, byte b) {
        this.a = b;
        this.b = uc8Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        uc8 uc8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                rs1 rs1Var = uc8Var.J;
                if (rs1Var != null) {
                    rs1Var.E(num.intValue());
                    return;
                }
                return;
            default:
                uc8Var.r = false;
                uc8Var.R.setLoading(false);
                if (((Boolean) obj).booleanValue()) {
                    uc8Var.B0();
                    uc8Var.finishFragment();
                    uc8Var.J0();
                    return;
                }
                return;
        }
    }
}

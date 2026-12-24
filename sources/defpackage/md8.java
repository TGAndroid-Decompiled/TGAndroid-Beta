package defpackage;
public final class md8 implements cqc {
    public final byte a;
    public final oe8 b;

    public md8(oe8 oe8Var, byte b) {
        this.a = b;
        this.b = oe8Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        oe8 oe8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                ks1 ks1Var = oe8Var.J;
                if (ks1Var != null) {
                    ks1Var.E(num.intValue());
                    return;
                }
                return;
            default:
                oe8Var.r = false;
                oe8Var.R.setLoading(false);
                if (((Boolean) obj).booleanValue()) {
                    oe8Var.B0();
                    oe8Var.finishFragment();
                    oe8Var.J0();
                    return;
                }
                return;
        }
    }
}

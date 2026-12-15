package defpackage;
public final class ub8 implements xmc {
    public final byte a;
    public final xc8 b;

    public ub8(xc8 xc8Var, byte b) {
        this.a = b;
        this.b = xc8Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        xc8 xc8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                rs1 rs1Var = xc8Var.J;
                if (rs1Var != null) {
                    rs1Var.E(num.intValue());
                    return;
                }
                return;
            default:
                xc8Var.r = false;
                xc8Var.R.setLoading(false);
                if (((Boolean) obj).booleanValue()) {
                    xc8Var.B0();
                    xc8Var.finishFragment();
                    xc8Var.J0();
                    return;
                }
                return;
        }
    }
}

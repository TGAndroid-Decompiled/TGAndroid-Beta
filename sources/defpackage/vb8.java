package defpackage;
public final class vb8 implements zmc {
    public final byte a;
    public final yc8 b;

    public vb8(yc8 yc8Var, byte b) {
        this.a = b;
        this.b = yc8Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        yc8 yc8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                rs1 rs1Var = yc8Var.J;
                if (rs1Var != null) {
                    rs1Var.E(num.intValue());
                    return;
                }
                return;
            default:
                yc8Var.r = false;
                yc8Var.R.setLoading(false);
                if (((Boolean) obj).booleanValue()) {
                    yc8Var.B0();
                    yc8Var.finishFragment();
                    yc8Var.J0();
                    return;
                }
                return;
        }
    }
}

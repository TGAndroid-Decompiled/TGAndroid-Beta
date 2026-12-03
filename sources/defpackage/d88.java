package defpackage;
public final class d88 implements pic {
    public final byte a;
    public final g98 b;

    public d88(g98 g98Var, byte b) {
        this.a = b;
        this.b = g98Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        g98 g98Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                is1 is1Var = g98Var.J;
                if (is1Var != null) {
                    is1Var.D(num.intValue());
                    return;
                }
                return;
            default:
                g98Var.r = false;
                g98Var.R.setLoading(false);
                if (((Boolean) obj).booleanValue()) {
                    g98Var.A0();
                    g98Var.finishFragment();
                    g98Var.I0();
                    return;
                }
                return;
        }
    }
}

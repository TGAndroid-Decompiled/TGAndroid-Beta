package defpackage;
public final class c58 implements gfc {
    public final byte a;
    public final g68 b;

    public c58(g68 g68Var, byte b) {
        this.a = b;
        this.b = g68Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        g68 g68Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                kr1 kr1Var = g68Var.J;
                if (kr1Var != null) {
                    kr1Var.F(num.intValue());
                    return;
                }
                return;
            default:
                g68Var.r = false;
                g68Var.R.setLoading(false);
                if (((Boolean) obj).booleanValue()) {
                    g68Var.z0();
                    g68Var.finishFragment();
                    g68Var.H0();
                    return;
                }
                return;
        }
    }
}

package defpackage;
public final class k78 implements phc {
    public final byte a;
    public final n88 b;

    public k78(n88 n88Var, byte b) {
        this.a = b;
        this.b = n88Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        n88 n88Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                vr1 vr1Var = n88Var.J;
                if (vr1Var != null) {
                    vr1Var.E(num.intValue());
                    return;
                }
                return;
            default:
                n88Var.r = false;
                n88Var.R.setLoading(false);
                if (((Boolean) obj).booleanValue()) {
                    n88Var.z0();
                    n88Var.finishFragment();
                    n88Var.H0();
                    return;
                }
                return;
        }
    }
}

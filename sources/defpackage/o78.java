package defpackage;
public final class o78 implements vhc {
    public final byte a;
    public final r88 b;

    public o78(r88 r88Var, byte b) {
        this.a = b;
        this.b = r88Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        r88 r88Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                vr1 vr1Var = r88Var.J;
                if (vr1Var != null) {
                    vr1Var.E(num.intValue());
                    return;
                }
                return;
            default:
                r88Var.r = false;
                r88Var.R.setLoading(false);
                if (((Boolean) obj).booleanValue()) {
                    r88Var.A0();
                    r88Var.finishFragment();
                    r88Var.I0();
                    return;
                }
                return;
        }
    }
}

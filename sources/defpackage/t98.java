package defpackage;
public final class t98 implements mkc {
    public final byte a;
    public final wa8 b;

    public t98(wa8 wa8Var, byte b) {
        this.a = b;
        this.b = wa8Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        wa8 wa8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                os1 os1Var = wa8Var.J;
                if (os1Var != null) {
                    os1Var.E(num.intValue());
                    return;
                }
                return;
            default:
                wa8Var.r = false;
                wa8Var.R.setLoading(false);
                if (((Boolean) obj).booleanValue()) {
                    wa8Var.A0();
                    wa8Var.finishFragment();
                    wa8Var.I0();
                    return;
                }
                return;
        }
    }
}

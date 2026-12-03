package defpackage;
public final class e88 implements qic {
    public final byte a;
    public final h98 b;

    public e88(h98 h98Var, byte b) {
        this.a = b;
        this.b = h98Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        h98 h98Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                js1 js1Var = h98Var.J;
                if (js1Var != null) {
                    js1Var.D(num.intValue());
                    return;
                }
                return;
            default:
                h98Var.r = false;
                h98Var.R.setLoading(false);
                if (((Boolean) obj).booleanValue()) {
                    h98Var.A0();
                    h98Var.finishFragment();
                    h98Var.I0();
                    return;
                }
                return;
        }
    }
}

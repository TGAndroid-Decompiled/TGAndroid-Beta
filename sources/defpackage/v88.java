package defpackage;
public final class v88 implements yjf {
    public final byte a;
    public final w98 b;

    public v88(w98 w98Var, byte b) {
        this.a = b;
        this.b = w98Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        w98 w98Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                tr1 tr1Var = w98Var.M;
                if (tr1Var != null) {
                    tr1Var.C(num.intValue());
                    return;
                }
                return;
            default:
                w98Var.r = false;
                w98Var.U.setLoading(false);
                if (((Boolean) obj).booleanValue()) {
                    w98Var.I0();
                    w98Var.finishFragment();
                    w98Var.Q0();
                    return;
                }
                return;
        }
    }
}

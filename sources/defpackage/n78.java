package defpackage;
public final class n78 implements shc {
    public final byte a;
    public final q88 b;

    public n78(q88 q88Var, byte b) {
        this.a = b;
        this.b = q88Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        q88 q88Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                vr1 vr1Var = q88Var.J;
                if (vr1Var != null) {
                    vr1Var.E(num.intValue());
                    return;
                }
                return;
            default:
                q88Var.r = false;
                q88Var.R.setLoading(false);
                if (((Boolean) obj).booleanValue()) {
                    q88Var.z0();
                    q88Var.finishFragment();
                    q88Var.H0();
                    return;
                }
                return;
        }
    }
}

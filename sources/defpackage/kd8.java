package defpackage;
public final class kd8 implements ubf {
    public final byte a;
    public final ne8 b;

    public kd8(ne8 ne8Var, byte b) {
        this.a = b;
        this.b = ne8Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ne8 ne8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                os1 os1Var = ne8Var.M;
                if (os1Var != null) {
                    os1Var.E(num.intValue());
                    return;
                }
                return;
            default:
                ne8Var.r = false;
                ne8Var.U.setLoading(false);
                if (((Boolean) obj).booleanValue()) {
                    ne8Var.I0();
                    ne8Var.finishFragment();
                    ne8Var.Q0();
                    return;
                }
                return;
        }
    }
}

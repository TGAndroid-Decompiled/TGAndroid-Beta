package defpackage;
public final class oi8 implements yvc {
    public final byte a;
    public final qj8 b;

    public oi8(qj8 qj8Var, byte b) {
        this.a = b;
        this.b = qj8Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        qj8 qj8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                jt1 jt1Var = qj8Var.M;
                if (jt1Var != null) {
                    jt1Var.E(num.intValue());
                    return;
                }
                return;
            default:
                qj8Var.r = false;
                qj8Var.U.setLoading(false);
                if (((Boolean) obj).booleanValue()) {
                    qj8Var.I0();
                    qj8Var.finishFragment();
                    qj8Var.Q0();
                    return;
                }
                return;
        }
    }
}

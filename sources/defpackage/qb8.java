package defpackage;
public final class qb8 implements d8f {
    public final byte a;
    public final uc8 b;

    public qb8(uc8 uc8Var, byte b) {
        this.a = b;
        this.b = uc8Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        uc8 uc8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                ms1 ms1Var = uc8Var.M;
                if (ms1Var != null) {
                    ms1Var.E(num.intValue());
                    return;
                }
                return;
            default:
                uc8Var.r = false;
                uc8Var.U.setLoading(false);
                if (((Boolean) obj).booleanValue()) {
                    uc8Var.I0();
                    uc8Var.finishFragment();
                    uc8Var.Q0();
                    return;
                }
                return;
        }
    }
}

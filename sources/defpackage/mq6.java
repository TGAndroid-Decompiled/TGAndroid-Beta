package defpackage;
public final class mq6 implements wd {
    public final byte a;
    public final ut6 b;

    public mq6(ut6 ut6Var, byte b) {
        this.a = b;
        this.b = ut6Var;
    }

    @Override
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        ut6 ut6Var = this.b;
        switch (b) {
            case 0:
                ut6Var.b[ut6Var.a].d();
                ut6Var.G1(true, true);
                return;
            default:
                ut6Var.r0 = true;
                if (ut6Var.a != 0) {
                    ut6Var.S1(0, true, null, true);
                    return;
                }
                return;
        }
    }
}

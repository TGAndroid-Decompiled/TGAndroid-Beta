package defpackage;
public final class em6 implements re {
    public final byte a;
    public final kp6 b;

    public em6(kp6 kp6Var, byte b) {
        this.a = b;
        this.b = kp6Var;
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        kp6 kp6Var = this.b;
        switch (b) {
            case 0:
                kp6Var.b[kp6Var.a].e();
                kp6Var.O1(true, true);
                return;
            default:
                kp6Var.r0 = true;
                if (kp6Var.a != 0) {
                    kp6Var.a2(0, true, null, true);
                    return;
                }
                return;
        }
    }
}

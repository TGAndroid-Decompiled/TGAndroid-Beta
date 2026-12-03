package defpackage;
public final class li6 implements md {
    public final byte a;
    public final rl6 b;

    public li6(rl6 rl6Var, byte b) {
        this.a = b;
        this.b = rl6Var;
    }

    @Override
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        rl6 rl6Var = this.b;
        switch (b) {
            case 0:
                rl6Var.b[rl6Var.a].e();
                rl6Var.y1(true, true);
                return;
            default:
                rl6Var.m0 = true;
                if (rl6Var.a != 0) {
                    rl6Var.J1(0, true, null, true);
                    return;
                }
                return;
        }
    }
}

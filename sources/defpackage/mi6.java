package defpackage;
public final class mi6 implements md {
    public final byte a;
    public final sl6 b;

    public mi6(sl6 sl6Var, byte b) {
        this.a = b;
        this.b = sl6Var;
    }

    @Override
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        sl6 sl6Var = this.b;
        switch (b) {
            case 0:
                sl6Var.b[sl6Var.a].e();
                sl6Var.y1(true, true);
                return;
            default:
                sl6Var.m0 = true;
                if (sl6Var.a != 0) {
                    sl6Var.J1(0, true, null, true);
                    return;
                }
                return;
        }
    }
}

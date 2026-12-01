package defpackage;
public final class sh6 implements ed {
    public final byte a;
    public final yk6 b;

    public sh6(yk6 yk6Var, byte b) {
        this.a = b;
        this.b = yk6Var;
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        yk6 yk6Var = this.b;
        switch (b) {
            case 0:
                yk6Var.b[yk6Var.a].e();
                yk6Var.x1(true, true);
                return;
            default:
                yk6Var.m0 = true;
                if (yk6Var.a != 0) {
                    yk6Var.I1(0, true, null, true);
                    return;
                }
                return;
        }
    }
}

package defpackage;
public final class ni6 implements nd {
    public final byte a;
    public final tl6 b;

    public ni6(tl6 tl6Var, byte b) {
        this.a = b;
        this.b = tl6Var;
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        tl6 tl6Var = this.b;
        switch (b) {
            case 0:
                tl6Var.b[tl6Var.a].e();
                tl6Var.y1(true, true);
                return;
            default:
                tl6Var.m0 = true;
                if (tl6Var.a != 0) {
                    tl6Var.J1(0, true, null, true);
                    return;
                }
                return;
        }
    }
}

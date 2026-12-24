package defpackage;
public final class tl6 implements vd {
    public final byte a;
    public final cp6 b;

    public tl6(cp6 cp6Var, byte b) {
        this.a = b;
        this.b = cp6Var;
    }

    @Override
    public final void u(de deVar, int i) {
        byte b = this.a;
        cp6 cp6Var = this.b;
        switch (b) {
            case 0:
                cp6Var.b[cp6Var.a].e();
                cp6Var.H1(true, true);
                return;
            default:
                cp6Var.o0 = true;
                if (cp6Var.a != 0) {
                    cp6Var.T1(0, true, null, true);
                    return;
                }
                return;
        }
    }
}

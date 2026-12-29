package defpackage;
public final class eb8 implements re {
    public final byte a;
    public final ib8 b;

    public eb8(ib8 ib8Var, byte b) {
        this.a = b;
        this.b = ib8Var;
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        ib8 ib8Var = this.b;
        switch (b) {
            case 0:
                ib8Var.c(true);
                ib8Var.U.V1(null, 0, true);
                return;
            default:
                ib8Var.c(true);
                ib8Var.U.finishFragment();
                return;
        }
    }
}

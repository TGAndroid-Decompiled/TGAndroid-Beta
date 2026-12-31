package defpackage;
public final class p68 implements te {
    public final byte a;
    public final t68 b;

    public p68(t68 t68Var, byte b) {
        this.a = b;
        this.b = t68Var;
    }

    @Override
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        t68 t68Var = this.b;
        switch (b) {
            case 0:
                t68Var.c(true);
                t68Var.U.V1(null, 0, true);
                return;
            default:
                t68Var.c(true);
                t68Var.U.finishFragment();
                return;
        }
    }
}

package defpackage;
public final class r58 implements md {
    public final byte a;
    public final w58 b;

    public r58(w58 w58Var, byte b) {
        this.a = b;
        this.b = w58Var;
    }

    @Override
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        w58 w58Var = this.b;
        switch (b) {
            case 0:
                w58Var.c(true);
                w58Var.R.N1(null, 0, true);
                return;
            default:
                w58Var.c(true);
                w58Var.R.finishFragment();
                return;
        }
    }
}

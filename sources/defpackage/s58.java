package defpackage;
public final class s58 implements nd {
    public final byte a;
    public final x58 b;

    public s58(x58 x58Var, byte b) {
        this.a = b;
        this.b = x58Var;
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        x58 x58Var = this.b;
        switch (b) {
            case 0:
                x58Var.c(true);
                x58Var.R.N1(null, 0, true);
                return;
            default:
                x58Var.c(true);
                x58Var.R.finishFragment();
                return;
        }
    }
}

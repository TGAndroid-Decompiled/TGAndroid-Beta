package defpackage;
public final class c58 implements ed {
    public final byte a;
    public final h58 b;

    public c58(h58 h58Var, byte b) {
        this.a = b;
        this.b = h58Var;
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        h58 h58Var = this.b;
        switch (b) {
            case 0:
                h58Var.c(true);
                h58Var.R.N1(null, 0, true);
                return;
            default:
                h58Var.c(true);
                h58Var.R.finishFragment();
                return;
        }
    }
}

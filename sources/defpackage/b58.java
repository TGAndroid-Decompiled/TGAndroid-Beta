package defpackage;
public final class b58 implements ed {
    public final byte a;
    public final f58 b;

    public b58(f58 f58Var, byte b) {
        this.a = b;
        this.b = f58Var;
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        f58 f58Var = this.b;
        switch (b) {
            case 0:
                f58Var.c(true);
                f58Var.R.M1(null, 0, true);
                return;
            default:
                f58Var.c(true);
                f58Var.R.finishFragment();
                return;
        }
    }
}

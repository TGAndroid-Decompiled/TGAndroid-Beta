package defpackage;
public final class r28 implements ed {
    public final byte a;
    public final v28 b;

    public r28(v28 v28Var, byte b) {
        this.a = b;
        this.b = v28Var;
    }

    @Override
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        v28 v28Var = this.b;
        switch (b) {
            case 0:
                v28Var.c(true);
                v28Var.R.M1(null, 0, true);
                return;
            default:
                v28Var.c(true);
                v28Var.R.finishFragment();
                return;
        }
    }
}

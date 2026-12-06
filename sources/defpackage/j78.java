package defpackage;
public final class j78 implements td {
    public final byte a;
    public final n78 b;

    public j78(n78 n78Var, byte b) {
        this.a = b;
        this.b = n78Var;
    }

    @Override
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        n78 n78Var = this.b;
        switch (b) {
            case 0:
                n78Var.c(true);
                n78Var.R.N1(null, 0, true);
                return;
            default:
                n78Var.c(true);
                n78Var.R.finishFragment();
                return;
        }
    }
}

package defpackage;
public final class o88 implements vd {
    public final byte a;
    public final s88 b;

    public o88(s88 s88Var, byte b) {
        this.a = b;
        this.b = s88Var;
    }

    @Override
    public final void m(de deVar, int i) {
        byte b = this.a;
        s88 s88Var = this.b;
        switch (b) {
            case 0:
                s88Var.c(true);
                s88Var.R.N1(null, 0, true);
                return;
            default:
                s88Var.c(true);
                s88Var.R.finishFragment();
                return;
        }
    }
}

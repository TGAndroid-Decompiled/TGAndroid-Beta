package defpackage;
public final class j98 implements vd {
    public final byte a;
    public final n98 b;

    public j98(n98 n98Var, byte b) {
        this.a = b;
        this.b = n98Var;
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        n98 n98Var = this.b;
        switch (b) {
            case 0:
                n98Var.c(true);
                n98Var.R.O1(null, 0, true);
                return;
            default:
                n98Var.c(true);
                n98Var.R.finishFragment();
                return;
        }
    }
}

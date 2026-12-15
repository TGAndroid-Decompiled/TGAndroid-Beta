package defpackage;
public final class g98 implements vd {
    public final byte a;
    public final k98 b;

    public g98(k98 k98Var, byte b) {
        this.a = b;
        this.b = k98Var;
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        k98 k98Var = this.b;
        switch (b) {
            case 0:
                k98Var.c(true);
                k98Var.R.O1(null, 0, true);
                return;
            default:
                k98Var.c(true);
                k98Var.R.finishFragment();
                return;
        }
    }
}

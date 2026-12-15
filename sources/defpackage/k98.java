package defpackage;
public final class k98 implements vd {
    public final byte a;
    public final o98 b;

    public k98(o98 o98Var, byte b) {
        this.a = b;
        this.b = o98Var;
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        o98 o98Var = this.b;
        switch (b) {
            case 0:
                o98Var.c(true);
                o98Var.R.O1(null, 0, true);
                return;
            default:
                o98Var.c(true);
                o98Var.R.finishFragment();
                return;
        }
    }
}

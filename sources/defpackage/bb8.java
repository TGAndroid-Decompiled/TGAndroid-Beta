package defpackage;
public final class bb8 implements vd {
    public final byte a;
    public final fb8 b;

    public bb8(fb8 fb8Var, byte b) {
        this.a = b;
        this.b = fb8Var;
    }

    @Override
    public final void u(de deVar, int i) {
        byte b = this.a;
        fb8 fb8Var = this.b;
        switch (b) {
            case 0:
                fb8Var.c(true);
                fb8Var.R.O1(null, 0, true);
                return;
            default:
                fb8Var.c(true);
                fb8Var.R.finishFragment();
                return;
        }
    }
}

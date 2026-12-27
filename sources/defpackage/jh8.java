package defpackage;
public final class jh8 implements ve {
    public final byte a;
    public final nh8 b;

    public jh8(nh8 nh8Var, byte b) {
        this.a = b;
        this.b = nh8Var;
    }

    @Override
    public final void o(df dfVar, int i) {
        byte b = this.a;
        nh8 nh8Var = this.b;
        switch (b) {
            case 0:
                nh8Var.c(true);
                nh8Var.U.V1(null, 0, true);
                return;
            default:
                nh8Var.c(true);
                nh8Var.U.finishFragment();
                return;
        }
    }
}

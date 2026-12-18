package defpackage;
public final class ls6 implements wd {
    public final byte a;
    public final ys6 b;

    public ls6(ys6 ys6Var, byte b) {
        this.a = b;
        this.b = ys6Var;
    }

    @Override
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        ys6 ys6Var = this.b;
        switch (b) {
            case 0:
                ys6Var.c(true);
                ys6Var.y0.S1(0, true, null, true);
                return;
            default:
                ys6Var.y0.S1(0, true, null, true);
                return;
        }
    }
}

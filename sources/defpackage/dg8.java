package defpackage;
public final class dg8 implements wd {
    public final byte a;
    public final hg8 b;

    public dg8(hg8 hg8Var, byte b) {
        this.a = b;
        this.b = hg8Var;
    }

    @Override
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        hg8 hg8Var = this.b;
        switch (b) {
            case 0:
                hg8Var.c(true);
                hg8Var.U.V1(null, 0, true);
                return;
            default:
                hg8Var.c(true);
                hg8Var.U.finishFragment();
                return;
        }
    }
}

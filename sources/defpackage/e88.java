package defpackage;
public final class e88 implements ud {
    public final byte a;
    public final i88 b;

    public e88(i88 i88Var, byte b) {
        this.a = b;
        this.b = i88Var;
    }

    @Override
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        i88 i88Var = this.b;
        switch (b) {
            case 0:
                i88Var.c(true);
                i88Var.R.O1(null, 0, true);
                return;
            default:
                i88Var.c(true);
                i88Var.R.finishFragment();
                return;
        }
    }
}

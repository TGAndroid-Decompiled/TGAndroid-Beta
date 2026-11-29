package defpackage;
public final class b38 implements fe {
    public final byte a;
    public final f38 b;

    public b38(f38 f38Var, byte b) {
        this.a = b;
        this.b = f38Var;
    }

    @Override
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        f38 f38Var = this.b;
        switch (b) {
            case 0:
                f38Var.c(true);
                f38Var.R.N1(null, 0, true);
                return;
            default:
                f38Var.c(true);
                f38Var.R.finishFragment();
                return;
        }
    }
}

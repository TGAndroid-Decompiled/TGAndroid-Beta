package defpackage;
public final class c78 implements nd {
    public final byte a;
    public final g78 b;

    public c78(g78 g78Var, byte b) {
        this.a = b;
        this.b = g78Var;
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        g78 g78Var = this.b;
        switch (b) {
            case 0:
                g78Var.c(true);
                g78Var.R.N1(null, 0, true);
                return;
            default:
                g78Var.c(true);
                g78Var.R.finishFragment();
                return;
        }
    }
}

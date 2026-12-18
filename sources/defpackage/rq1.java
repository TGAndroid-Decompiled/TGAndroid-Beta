package defpackage;
public final class rq1 implements Runnable {
    public final byte a;
    public final g00 b;

    public rq1(g00 g00Var, byte b) {
        this.a = b;
        this.b = g00Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g00 g00Var = this.b;
        switch (b) {
            case 0:
                cm.H3(g00Var);
                return;
            default:
                lw8 lw8Var = (lw8) g00Var.j2;
                bf2 bf2Var = lw8Var.n;
                if (bf2Var != null && bf2Var.getDelegate() != null) {
                    lw8Var.n.getDelegate().k1(lw8Var.n, false);
                    return;
                }
                return;
        }
    }
}

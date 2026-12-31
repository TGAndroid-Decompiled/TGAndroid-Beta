package defpackage;
public final class q17 implements f27 {
    public final byte a;
    public final g27 b;
    public final long c;

    public q17(g27 g27Var, long j, byte b) {
        this.a = b;
        this.b = g27Var;
        this.c = j;
    }

    @Override
    public final void a(l07 l07Var) {
        byte b = this.a;
        long j = this.c;
        g27 g27Var = this.b;
        switch (b) {
            case 0:
                n17 n17Var = g27Var.j;
                n17Var.t();
                n17Var.t.W((int) j);
                return;
            default:
                n17 n17Var2 = g27Var.j;
                n17Var2.t();
                n17Var2.t.f(j);
                return;
        }
    }
}

package defpackage;
public final class j47 implements w47 {
    public final byte a;
    public final x47 b;
    public final long c;

    public j47(x47 x47Var, long j, byte b) {
        this.a = b;
        this.b = x47Var;
        this.c = j;
    }

    @Override
    public final void a(d37 d37Var) {
        byte b = this.a;
        long j = this.c;
        x47 x47Var = this.b;
        switch (b) {
            case 0:
                g47 g47Var = x47Var.j;
                g47Var.t();
                g47Var.t.W((int) j);
                return;
            default:
                g47 g47Var2 = x47Var.j;
                g47Var2.t();
                g47Var2.t.g(j);
                return;
        }
    }
}

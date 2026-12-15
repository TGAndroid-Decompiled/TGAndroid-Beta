package defpackage;
public final class g47 implements t47 {
    public final byte a;
    public final u47 b;
    public final long c;

    public g47(u47 u47Var, long j, byte b) {
        this.a = b;
        this.b = u47Var;
        this.c = j;
    }

    @Override
    public final void a(a37 a37Var) {
        byte b = this.a;
        long j = this.c;
        u47 u47Var = this.b;
        switch (b) {
            case 0:
                d47 d47Var = u47Var.j;
                d47Var.t();
                d47Var.t.W((int) j);
                return;
            default:
                d47 d47Var2 = u47Var.j;
                d47Var2.t();
                d47Var2.t.g(j);
                return;
        }
    }
}

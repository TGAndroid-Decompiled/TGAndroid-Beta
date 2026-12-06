package defpackage;
public final class p27 implements d37 {
    public final byte a;
    public final e37 b;
    public final long c;

    public p27(e37 e37Var, long j, byte b) {
        this.a = b;
        this.b = e37Var;
        this.c = j;
    }

    @Override
    public final void a(l17 l17Var) {
        byte b = this.a;
        long j = this.c;
        e37 e37Var = this.b;
        switch (b) {
            case 0:
                m27 m27Var = e37Var.j;
                m27Var.t();
                m27Var.t.W((int) j);
                return;
            default:
                m27 m27Var2 = e37Var.j;
                m27Var2.t();
                m27Var2.t.f(j);
                return;
        }
    }
}

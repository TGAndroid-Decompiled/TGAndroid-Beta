package defpackage;
public final class g47 implements u47 {
    public final byte a;
    public final v47 b;
    public final long c;

    public g47(v47 v47Var, long j, byte b) {
        this.a = b;
        this.b = v47Var;
        this.c = j;
    }

    @Override
    public final void a(c37 c37Var) {
        byte b = this.a;
        long j = this.c;
        v47 v47Var = this.b;
        switch (b) {
            case 0:
                d47 d47Var = v47Var.j;
                d47Var.t();
                d47Var.t.W((int) j);
                return;
            default:
                d47 d47Var2 = v47Var.j;
                d47Var2.t();
                d47Var2.t.d(j);
                return;
        }
    }
}

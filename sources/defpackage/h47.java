package defpackage;
public final class h47 implements u47 {
    public final byte a;
    public final v47 b;
    public final long c;

    public h47(v47 v47Var, long j, byte b) {
        this.a = b;
        this.b = v47Var;
        this.c = j;
    }

    @Override
    public final void a(b37 b37Var) {
        byte b = this.a;
        long j = this.c;
        v47 v47Var = this.b;
        switch (b) {
            case 0:
                e47 e47Var = v47Var.j;
                e47Var.t();
                e47Var.t.W((int) j);
                return;
            default:
                e47 e47Var2 = v47Var.j;
                e47Var2.t();
                e47Var2.t.g(j);
                return;
        }
    }
}

package defpackage;
public final class h37 implements v37 {
    public final byte a;
    public final w37 b;
    public final long c;

    public h37(w37 w37Var, long j, byte b) {
        this.a = b;
        this.b = w37Var;
        this.c = j;
    }

    @Override
    public final void a(d27 d27Var) {
        byte b = this.a;
        long j = this.c;
        w37 w37Var = this.b;
        switch (b) {
            case 0:
                e37 e37Var = w37Var.j;
                e37Var.t();
                e37Var.t.W((int) j);
                return;
            default:
                e37 e37Var2 = w37Var.j;
                e37Var2.t();
                e37Var2.t.e(j);
                return;
        }
    }
}

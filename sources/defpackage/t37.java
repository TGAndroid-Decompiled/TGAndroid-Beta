package defpackage;
public final class t37 implements h47 {
    public final byte a;
    public final i47 b;
    public final long c;

    public t37(i47 i47Var, long j, byte b) {
        this.a = b;
        this.b = i47Var;
        this.c = j;
    }

    @Override
    public final void a(p27 p27Var) {
        byte b = this.a;
        long j = this.c;
        i47 i47Var = this.b;
        switch (b) {
            case 0:
                q37 q37Var = i47Var.j;
                q37Var.t();
                q37Var.t.W((int) j);
                return;
            default:
                q37 q37Var2 = i47Var.j;
                q37Var2.t();
                q37Var2.t.f(j);
                return;
        }
    }
}

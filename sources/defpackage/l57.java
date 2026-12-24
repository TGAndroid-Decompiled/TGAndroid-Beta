package defpackage;
public final class l57 implements y57 {
    public final byte a;
    public final z57 b;
    public final long c;

    public l57(z57 z57Var, long j, byte b) {
        this.a = b;
        this.b = z57Var;
        this.c = j;
    }

    @Override
    public final void a(g47 g47Var) {
        byte b = this.a;
        long j = this.c;
        z57 z57Var = this.b;
        switch (b) {
            case 0:
                i57 i57Var = z57Var.j;
                i57Var.t();
                i57Var.t.W((int) j);
                return;
            default:
                i57 i57Var2 = z57Var.j;
                i57Var2.t();
                i57Var2.t.d(j);
                return;
        }
    }
}

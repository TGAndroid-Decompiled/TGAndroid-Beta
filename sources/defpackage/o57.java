package defpackage;
public final class o57 implements c67 {
    public final byte a;
    public final d67 b;
    public final long c;

    public o57(d67 d67Var, long j, byte b) {
        this.a = b;
        this.b = d67Var;
        this.c = j;
    }

    @Override
    public final void a(j47 j47Var) {
        byte b = this.a;
        long j = this.c;
        d67 d67Var = this.b;
        switch (b) {
            case 0:
                l57 l57Var = d67Var.j;
                l57Var.t();
                l57Var.t.W((int) j);
                return;
            default:
                l57 l57Var2 = d67Var.j;
                l57Var2.t();
                l57Var2.t.d(j);
                return;
        }
    }
}

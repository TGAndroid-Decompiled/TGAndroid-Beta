package defpackage;
public final class f17 implements t17 {
    public final byte a;
    public final u17 b;
    public final long c;

    public f17(u17 u17Var, long j, byte b) {
        this.a = b;
        this.b = u17Var;
        this.c = j;
    }

    @Override
    public final void a(b07 b07Var) {
        byte b = this.a;
        long j = this.c;
        u17 u17Var = this.b;
        switch (b) {
            case 0:
                c17 c17Var = u17Var.j;
                c17Var.t();
                c17Var.t.W((int) j);
                return;
            default:
                c17 c17Var2 = u17Var.j;
                c17Var2.t();
                c17Var2.t.d(j);
                return;
        }
    }
}

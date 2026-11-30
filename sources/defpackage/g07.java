package defpackage;
public final class g07 implements u07 {
    public final byte a;
    public final v07 b;
    public final long c;

    public g07(v07 v07Var, long j, byte b) {
        this.a = b;
        this.b = v07Var;
        this.c = j;
    }

    @Override
    public final void a(cz6 cz6Var) {
        byte b = this.a;
        long j = this.c;
        v07 v07Var = this.b;
        switch (b) {
            case 0:
                d07 d07Var = v07Var.j;
                d07Var.t();
                d07Var.t.W((int) j);
                return;
            default:
                d07 d07Var2 = v07Var.j;
                d07Var2.t();
                d07Var2.t.g(j);
                return;
        }
    }
}

package defpackage;
public final class j27 implements x27 {
    public final byte a;
    public final y27 b;
    public final long c;

    public j27(y27 y27Var, long j, byte b) {
        this.a = b;
        this.b = y27Var;
        this.c = j;
    }

    @Override
    public final void a(f17 f17Var) {
        byte b = this.a;
        long j = this.c;
        y27 y27Var = this.b;
        switch (b) {
            case 0:
                g27 g27Var = y27Var.j;
                g27Var.t();
                g27Var.t.W((int) j);
                return;
            default:
                g27 g27Var2 = y27Var.j;
                g27Var2.t();
                g27Var2.t.d(j);
                return;
        }
    }
}

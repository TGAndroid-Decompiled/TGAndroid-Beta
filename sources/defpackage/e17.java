package defpackage;
public final class e17 implements s17 {
    public final byte a;
    public final t17 b;
    public final long c;

    public e17(t17 t17Var, long j, byte b) {
        this.a = b;
        this.b = t17Var;
        this.c = j;
    }

    @Override
    public final void a(a07 a07Var) {
        byte b = this.a;
        long j = this.c;
        t17 t17Var = this.b;
        switch (b) {
            case 0:
                b17 b17Var = t17Var.j;
                b17Var.t();
                b17Var.t.W((int) j);
                return;
            default:
                b17 b17Var2 = t17Var.j;
                b17Var2.t();
                b17Var2.t.d(j);
                return;
        }
    }
}

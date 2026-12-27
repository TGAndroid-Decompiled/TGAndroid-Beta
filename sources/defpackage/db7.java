package defpackage;
public final class db7 implements rb7 {
    public final byte a;
    public final sb7 b;
    public final long c;

    public db7(sb7 sb7Var, long j, byte b) {
        this.a = b;
        this.b = sb7Var;
        this.c = j;
    }

    @Override
    public final void a(z97 z97Var) {
        byte b = this.a;
        long j = this.c;
        sb7 sb7Var = this.b;
        switch (b) {
            case 0:
                ab7 ab7Var = sb7Var.j;
                ab7Var.t();
                ab7Var.t.W((int) j);
                return;
            default:
                ab7 ab7Var2 = sb7Var.j;
                ab7Var2.t();
                ab7Var2.t.c(j);
                return;
        }
    }
}

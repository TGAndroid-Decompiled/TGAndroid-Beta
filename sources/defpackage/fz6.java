package defpackage;
public final class fz6 implements tz6 {
    public final byte a;
    public final uz6 b;
    public final long c;

    public fz6(uz6 uz6Var, long j, byte b) {
        this.a = b;
        this.b = uz6Var;
        this.c = j;
    }

    @Override
    public final void a(by6 by6Var) {
        byte b = this.a;
        long j = this.c;
        uz6 uz6Var = this.b;
        switch (b) {
            case 0:
                cz6 cz6Var = uz6Var.j;
                cz6Var.t();
                cz6Var.t.W((int) j);
                return;
            default:
                cz6 cz6Var2 = uz6Var.j;
                cz6Var2.t();
                cz6Var2.t.g(j);
                return;
        }
    }
}

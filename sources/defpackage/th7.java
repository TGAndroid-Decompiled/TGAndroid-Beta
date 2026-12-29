package defpackage;
public final class th7 implements vm7 {
    public final mk7 a;
    public final long b;
    public final int c;
    public final boolean d;
    public final g8c e;
    public final long f;

    public th7(mk7 mk7Var, long j, int i, boolean z, g8c g8cVar, long j2) {
        this.a = mk7Var;
        this.b = j;
        this.c = i;
        this.d = z;
        this.e = g8cVar;
        this.f = j2;
    }

    @Override
    public final void a(int i) {
        mk7 mk7Var = this.a;
        long e = mk7Var.getUserConfig().e();
        long j = this.b;
        if (j == e) {
            mk7Var.J1().b();
        }
        mk7Var.W(j, 2, this.c, Math.max(0, i), this.d, this.e, this.f);
        mk7Var.H(1);
    }
}

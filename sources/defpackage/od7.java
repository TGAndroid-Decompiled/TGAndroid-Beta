package defpackage;
public final class od7 implements pi7 {
    public final gg7 a;
    public final long b;
    public final int c;
    public final boolean d;
    public final h4c e;
    public final long f;

    public od7(gg7 gg7Var, long j, int i, boolean z, h4c h4cVar, long j2) {
        this.a = gg7Var;
        this.b = j;
        this.c = i;
        this.d = z;
        this.e = h4cVar;
        this.f = j2;
    }

    @Override
    public final void a(int i) {
        gg7 gg7Var = this.a;
        long e = gg7Var.getUserConfig().e();
        long j = this.b;
        if (j == e) {
            gg7Var.J1().b();
        }
        gg7Var.W(j, 2, this.c, Math.max(0, i), this.d, this.e, this.f);
        gg7Var.H(1);
    }
}

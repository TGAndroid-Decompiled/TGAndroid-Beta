package defpackage;
public final class ng7 implements ql7 {
    public final gj7 a;
    public final long b;
    public final int c;
    public final boolean d;
    public final p5c e;
    public final long f;

    public ng7(gj7 gj7Var, long j, int i, boolean z, p5c p5cVar, long j2) {
        this.a = gj7Var;
        this.b = j;
        this.c = i;
        this.d = z;
        this.e = p5cVar;
        this.f = j2;
    }

    @Override
    public final void a(int i) {
        gj7 gj7Var = this.a;
        long e = gj7Var.getUserConfig().e();
        long j = this.b;
        if (j == e) {
            gj7Var.J1().b();
        }
        gj7Var.W(j, 2, this.c, Math.max(0, i), this.d, this.e, this.f);
        gj7Var.H(1);
    }
}

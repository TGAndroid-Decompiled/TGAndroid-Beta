package defpackage;
public final class rme implements f1a {
    public final f1a a;
    public final long b;

    public rme(f1a f1aVar, long j) {
        this.a = f1aVar;
        this.b = j;
    }

    @Override
    public final int a() {
        return this.a.a();
    }

    @Override
    public final boolean d() {
        return this.a.d();
    }

    @Override
    public final void e() {
        this.a.e();
    }

    @Override
    public final int o(long j) {
        return this.a.o(j - this.b);
    }

    @Override
    public final int p(dy3 dy3Var, wb3 wb3Var, int i) {
        int p = this.a.p(dy3Var, wb3Var, i);
        if (p == -4) {
            wb3Var.e += this.b;
        }
        return p;
    }
}

package defpackage;
public final class l41 implements v7c {
    public final int a;
    public final er4 b;
    public final rq3 c = new rq3();
    public er4 d;
    public v7c e;
    public long f;

    public l41(int i, int i2, er4 er4Var) {
        this.a = i2;
        this.b = er4Var;
    }

    @Override
    public final void a(long j, int i, int i2, int i3, u7c u7cVar) {
        long j2 = this.f;
        if (j2 != -9223372036854775807L && j >= j2) {
            this.e = this.c;
        }
        v7c v7cVar = this.e;
        String str = hic.a;
        v7cVar.a(j, i, i2, i3, u7cVar);
    }

    @Override
    public final void b(d38 d38Var, int i, int i2) {
        v7c v7cVar = this.e;
        String str = hic.a;
        v7cVar.e(i, d38Var);
    }

    @Override
    public final int c(z83 z83Var, int i, boolean z) {
        v7c v7cVar = this.e;
        String str = hic.a;
        return v7cVar.f(z83Var, i, z);
    }

    @Override
    public final void e(int i, d38 d38Var) {
        zzb.b(this, d38Var, i);
    }

    @Override
    public final int f(z83 z83Var, int i, boolean z) {
        return c(z83Var, i, z);
    }

    @Override
    public final void g(er4 er4Var) {
        er4 er4Var2 = this.b;
        if (er4Var2 != null) {
            er4Var = er4Var.d(er4Var2);
        }
        this.d = er4Var;
        v7c v7cVar = this.e;
        String str = hic.a;
        v7cVar.g(er4Var);
    }

    @Override
    public final void d(long j) {
    }
}

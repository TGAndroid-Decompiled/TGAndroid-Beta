package defpackage;
public final class k41 implements u7c {
    public final int a;
    public final cr4 b;
    public final qq3 c = new qq3();
    public cr4 d;
    public u7c e;
    public long f;

    public k41(int i, int i2, cr4 cr4Var) {
        this.a = i2;
        this.b = cr4Var;
    }

    @Override
    public final void a(long j, int i, int i2, int i3, t7c t7cVar) {
        long j2 = this.f;
        if (j2 != -9223372036854775807L && j >= j2) {
            this.e = this.c;
        }
        u7c u7cVar = this.e;
        String str = gic.a;
        u7cVar.a(j, i, i2, i3, t7cVar);
    }

    @Override
    public final void b(c38 c38Var, int i, int i2) {
        u7c u7cVar = this.e;
        String str = gic.a;
        u7cVar.e(i, c38Var);
    }

    @Override
    public final int c(y83 y83Var, int i, boolean z) {
        u7c u7cVar = this.e;
        String str = gic.a;
        return u7cVar.f(y83Var, i, z);
    }

    @Override
    public final void e(int i, c38 c38Var) {
        ttb.b(this, c38Var, i);
    }

    @Override
    public final int f(y83 y83Var, int i, boolean z) {
        return c(y83Var, i, z);
    }

    @Override
    public final void g(cr4 cr4Var) {
        cr4 cr4Var2 = this.b;
        if (cr4Var2 != null) {
            cr4Var = cr4Var.d(cr4Var2);
        }
        this.d = cr4Var;
        u7c u7cVar = this.e;
        String str = gic.a;
        u7cVar.g(cr4Var);
    }

    @Override
    public final void d(long j) {
    }
}

package defpackage;
public final class k41 implements v7c {
    public final int a;
    public final dr4 b;
    public final qq3 c = new qq3();
    public dr4 d;
    public v7c e;
    public long f;

    public k41(int i, int i2, dr4 dr4Var) {
        this.a = i2;
        this.b = dr4Var;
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
    public final int c(y83 y83Var, int i, boolean z) {
        v7c v7cVar = this.e;
        String str = hic.a;
        return v7cVar.f(y83Var, i, z);
    }

    @Override
    public final void e(int i, d38 d38Var) {
        utb.b(this, d38Var, i);
    }

    @Override
    public final int f(y83 y83Var, int i, boolean z) {
        return c(y83Var, i, z);
    }

    @Override
    public final void g(dr4 dr4Var) {
        dr4 dr4Var2 = this.b;
        if (dr4Var2 != null) {
            dr4Var = dr4Var.d(dr4Var2);
        }
        this.d = dr4Var;
        v7c v7cVar = this.e;
        String str = hic.a;
        v7cVar.g(dr4Var);
    }

    @Override
    public final void d(long j) {
    }
}

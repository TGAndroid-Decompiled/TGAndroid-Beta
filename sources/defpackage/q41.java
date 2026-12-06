package defpackage;
public final class q41 implements p9c {
    public final int a;
    public final or4 b;
    public final wq3 c = new wq3();
    public or4 d;
    public p9c e;
    public long f;

    public q41(int i, int i2, or4 or4Var) {
        this.a = i2;
        this.b = or4Var;
    }

    @Override
    public final void a(long j, int i, int i2, int i3, o9c o9cVar) {
        long j2 = this.f;
        if (j2 != -9223372036854775807L && j >= j2) {
            this.e = this.c;
        }
        p9c p9cVar = this.e;
        String str = dkc.a;
        p9cVar.a(j, i, i2, i3, o9cVar);
    }

    @Override
    public final void b(r48 r48Var, int i, int i2) {
        p9c p9cVar = this.e;
        String str = dkc.a;
        p9cVar.e(i, r48Var);
    }

    @Override
    public final int c(d93 d93Var, int i, boolean z) {
        p9c p9cVar = this.e;
        String str = dkc.a;
        return p9cVar.f(d93Var, i, z);
    }

    @Override
    public final void e(int i, r48 r48Var) {
        pvb.b(this, r48Var, i);
    }

    @Override
    public final int f(d93 d93Var, int i, boolean z) {
        return c(d93Var, i, z);
    }

    @Override
    public final void g(or4 or4Var) {
        or4 or4Var2 = this.b;
        if (or4Var2 != null) {
            or4Var = or4Var.d(or4Var2);
        }
        this.d = or4Var;
        p9c p9cVar = this.e;
        String str = dkc.a;
        p9cVar.g(or4Var);
    }

    @Override
    public final void d(long j) {
    }
}

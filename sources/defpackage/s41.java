package defpackage;
public final class s41 implements wec {
    public final int a;
    public final is4 b;
    public final sr3 c = new sr3();
    public is4 d;
    public wec e;
    public long f;

    public s41(int i, int i2, is4 is4Var) {
        this.a = i2;
        this.b = is4Var;
    }

    @Override
    public final void a(long j, int i, int i2, int i3, vec vecVar) {
        long j2 = this.f;
        if (j2 != -9223372036854775807L && j >= j2) {
            this.e = this.c;
        }
        wec wecVar = this.e;
        String str = spc.a;
        wecVar.a(j, i, i2, i3, vecVar);
    }

    @Override
    public final void b(m88 m88Var, int i, int i2) {
        wec wecVar = this.e;
        String str = spc.a;
        wecVar.e(i, m88Var);
    }

    @Override
    public final int c(p93 p93Var, int i, boolean z) {
        wec wecVar = this.e;
        String str = spc.a;
        return wecVar.f(p93Var, i, z);
    }

    @Override
    public final void e(int i, m88 m88Var) {
        m0c.b(this, m88Var, i);
    }

    @Override
    public final int f(p93 p93Var, int i, boolean z) {
        return c(p93Var, i, z);
    }

    @Override
    public final void g(is4 is4Var) {
        is4 is4Var2 = this.b;
        if (is4Var2 != null) {
            is4Var = is4Var.d(is4Var2);
        }
        this.d = is4Var;
        wec wecVar = this.e;
        String str = spc.a;
        wecVar.g(is4Var);
    }

    @Override
    public final void d(long j) {
    }
}

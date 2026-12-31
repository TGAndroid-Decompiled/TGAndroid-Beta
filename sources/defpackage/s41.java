package defpackage;
public final class s41 implements m8f {
    public final int a;
    public final qq4 b;
    public final pq3 c = new pq3();
    public qq4 d;
    public m8f e;
    public long f;

    public s41(int i, int i2, qq4 qq4Var) {
        this.a = i2;
        this.b = qq4Var;
    }

    @Override
    public final void a(long j, int i, int i2, int i3, l8f l8fVar) {
        long j2 = this.f;
        if (j2 != -9223372036854775807L && j >= j2) {
            this.e = this.c;
        }
        m8f m8fVar = this.e;
        String str = pjf.a;
        m8fVar.a(j, i, i2, i3, l8fVar);
    }

    @Override
    public final void b(h48 h48Var, int i, int i2) {
        m8f m8fVar = this.e;
        String str = pjf.a;
        m8fVar.e(i, h48Var);
    }

    @Override
    public final int c(l73 l73Var, int i, boolean z) {
        m8f m8fVar = this.e;
        String str = pjf.a;
        return m8fVar.f(l73Var, i, z);
    }

    @Override
    public final void e(int i, h48 h48Var) {
        loa.f(this, h48Var, i);
    }

    @Override
    public final int f(l73 l73Var, int i, boolean z) {
        return c(l73Var, i, z);
    }

    @Override
    public final void g(qq4 qq4Var) {
        qq4 qq4Var2 = this.b;
        if (qq4Var2 != null) {
            qq4Var = qq4Var.e(qq4Var2);
        }
        this.d = qq4Var;
        m8f m8fVar = this.e;
        String str = pjf.a;
        m8fVar.g(qq4Var);
    }

    @Override
    public final void d(long j) {
    }
}

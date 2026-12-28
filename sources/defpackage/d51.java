package defpackage;
public final class d51 implements axe {
    public final int a;
    public final dt4 b;
    public final es3 c = new es3();
    public dt4 d;
    public axe e;
    public long f;

    public d51(int i, int i2, dt4 dt4Var) {
        this.a = i2;
        this.b = dt4Var;
    }

    @Override
    public final void a(long j, int i, int i2, int i3, zwe zweVar) {
        long j2 = this.f;
        if (j2 != -9223372036854775807L && j >= j2) {
            this.e = this.c;
        }
        axe axeVar = this.e;
        String str = t7f.a;
        axeVar.a(j, i, i2, i3, zweVar);
    }

    @Override
    public final void b(z68 z68Var, int i, int i2) {
        axe axeVar = this.e;
        String str = t7f.a;
        axeVar.e(i, z68Var);
    }

    @Override
    public final int c(z83 z83Var, int i, boolean z) {
        axe axeVar = this.e;
        String str = t7f.a;
        return axeVar.f(z83Var, i, z);
    }

    @Override
    public final void e(int i, z68 z68Var) {
        emb.f(this, z68Var, i);
    }

    @Override
    public final int f(z83 z83Var, int i, boolean z) {
        return c(z83Var, i, z);
    }

    @Override
    public final void g(dt4 dt4Var) {
        dt4 dt4Var2 = this.b;
        if (dt4Var2 != null) {
            dt4Var = dt4Var.e(dt4Var2);
        }
        this.d = dt4Var;
        axe axeVar = this.e;
        String str = t7f.a;
        axeVar.g(dt4Var);
    }

    @Override
    public final void d(long j) {
    }
}

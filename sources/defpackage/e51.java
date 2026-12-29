package defpackage;
public final class e51 implements e0f {
    public final int a;
    public final et4 b;
    public final fs3 c = new fs3();
    public et4 d;
    public e0f e;
    public long f;

    public e51(int i, int i2, et4 et4Var) {
        this.a = i2;
        this.b = et4Var;
    }

    @Override
    public final void a(long j, int i, int i2, int i3, d0f d0fVar) {
        long j2 = this.f;
        if (j2 != -9223372036854775807L && j >= j2) {
            this.e = this.c;
        }
        e0f e0fVar = this.e;
        String str = lbf.a;
        e0fVar.a(j, i, i2, i3, d0fVar);
    }

    @Override
    public final void b(r88 r88Var, int i, int i2) {
        e0f e0fVar = this.e;
        String str = lbf.a;
        e0fVar.e(i, r88Var);
    }

    @Override
    public final int c(a93 a93Var, int i, boolean z) {
        e0f e0fVar = this.e;
        String str = lbf.a;
        return e0fVar.f(a93Var, i, z);
    }

    @Override
    public final void e(int i, r88 r88Var) {
        mob.f(this, r88Var, i);
    }

    @Override
    public final int f(a93 a93Var, int i, boolean z) {
        return c(a93Var, i, z);
    }

    @Override
    public final void g(et4 et4Var) {
        et4 et4Var2 = this.b;
        if (et4Var2 != null) {
            et4Var = et4Var.e(et4Var2);
        }
        this.d = et4Var;
        e0f e0fVar = this.e;
        String str = lbf.a;
        e0fVar.g(et4Var);
    }

    @Override
    public final void d(long j) {
    }
}

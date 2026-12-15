package defpackage;
public final class v41 implements dcc {
    public final int a;
    public final hs4 b;
    public final or3 c = new or3();
    public hs4 d;
    public dcc e;
    public long f;

    public v41(int i, int i2, hs4 hs4Var) {
        this.a = i2;
        this.b = hs4Var;
    }

    @Override
    public final void a(long j, int i, int i2, int i3, ccc cccVar) {
        long j2 = this.f;
        if (j2 != -9223372036854775807L && j >= j2) {
            this.e = this.c;
        }
        dcc dccVar = this.e;
        String str = nmc.a;
        dccVar.a(j, i, i2, i3, cccVar);
    }

    @Override
    public final void b(s68 s68Var, int i, int i2) {
        dcc dccVar = this.e;
        String str = nmc.a;
        dccVar.e(i, s68Var);
    }

    @Override
    public final int c(u93 u93Var, int i, boolean z) {
        dcc dccVar = this.e;
        String str = nmc.a;
        return dccVar.f(u93Var, i, z);
    }

    @Override
    public final void e(int i, s68 s68Var) {
        j4c.b(this, s68Var, i);
    }

    @Override
    public final int f(u93 u93Var, int i, boolean z) {
        return c(u93Var, i, z);
    }

    @Override
    public final void g(hs4 hs4Var) {
        hs4 hs4Var2 = this.b;
        if (hs4Var2 != null) {
            hs4Var = hs4Var.d(hs4Var2);
        }
        this.d = hs4Var;
        dcc dccVar = this.e;
        String str = nmc.a;
        dccVar.g(hs4Var);
    }

    @Override
    public final void d(long j) {
    }
}

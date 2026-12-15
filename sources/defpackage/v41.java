package defpackage;
public final class v41 implements hcc {
    public final int a;
    public final is4 b;
    public final pr3 c = new pr3();
    public is4 d;
    public hcc e;
    public long f;

    public v41(int i, int i2, is4 is4Var) {
        this.a = i2;
        this.b = is4Var;
    }

    @Override
    public final void a(long j, int i, int i2, int i3, gcc gccVar) {
        long j2 = this.f;
        if (j2 != -9223372036854775807L && j >= j2) {
            this.e = this.c;
        }
        hcc hccVar = this.e;
        String str = smc.a;
        hccVar.a(j, i, i2, i3, gccVar);
    }

    @Override
    public final void b(v68 v68Var, int i, int i2) {
        hcc hccVar = this.e;
        String str = smc.a;
        hccVar.e(i, v68Var);
    }

    @Override
    public final int c(u93 u93Var, int i, boolean z) {
        hcc hccVar = this.e;
        String str = smc.a;
        return hccVar.f(u93Var, i, z);
    }

    @Override
    public final void e(int i, v68 v68Var) {
        n4c.b(this, v68Var, i);
    }

    @Override
    public final int f(u93 u93Var, int i, boolean z) {
        return c(u93Var, i, z);
    }

    @Override
    public final void g(is4 is4Var) {
        is4 is4Var2 = this.b;
        if (is4Var2 != null) {
            is4Var = is4Var.d(is4Var2);
        }
        this.d = is4Var;
        hcc hccVar = this.e;
        String str = smc.a;
        hccVar.g(is4Var);
    }

    @Override
    public final void d(long j) {
    }
}

package defpackage;
public final class v41 implements wbc {
    public final int a;
    public final fs4 b;
    public final mr3 c = new mr3();
    public fs4 d;
    public wbc e;
    public long f;

    public v41(int i, int i2, fs4 fs4Var) {
        this.a = i2;
        this.b = fs4Var;
    }

    @Override
    public final void a(long j, int i, int i2, int i3, vbc vbcVar) {
        long j2 = this.f;
        if (j2 != -9223372036854775807L && j >= j2) {
            this.e = this.c;
        }
        wbc wbcVar = this.e;
        String str = gmc.a;
        wbcVar.a(j, i, i2, i3, vbcVar);
    }

    @Override
    public final void b(p68 p68Var, int i, int i2) {
        wbc wbcVar = this.e;
        String str = gmc.a;
        wbcVar.e(i, p68Var);
    }

    @Override
    public final int c(u93 u93Var, int i, boolean z) {
        wbc wbcVar = this.e;
        String str = gmc.a;
        return wbcVar.f(u93Var, i, z);
    }

    @Override
    public final void e(int i, p68 p68Var) {
        c4c.b(this, p68Var, i);
    }

    @Override
    public final int f(u93 u93Var, int i, boolean z) {
        return c(u93Var, i, z);
    }

    @Override
    public final void g(fs4 fs4Var) {
        fs4 fs4Var2 = this.b;
        if (fs4Var2 != null) {
            fs4Var = fs4Var.d(fs4Var2);
        }
        this.d = fs4Var;
        wbc wbcVar = this.e;
        String str = gmc.a;
        wbcVar.g(fs4Var);
    }

    @Override
    public final void d(long j) {
    }
}

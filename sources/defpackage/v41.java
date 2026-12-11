package defpackage;
public final class v41 implements dac {
    public final int a;
    public final sr4 b;
    public final yq3 c = new yq3();
    public sr4 d;
    public dac e;
    public long f;

    public v41(int i, int i2, sr4 sr4Var) {
        this.a = i2;
        this.b = sr4Var;
    }

    @Override
    public final void a(long j, int i, int i2, int i3, cac cacVar) {
        long j2 = this.f;
        if (j2 != -9223372036854775807L && j >= j2) {
            this.e = this.c;
        }
        dac dacVar = this.e;
        String str = nkc.a;
        dacVar.a(j, i, i2, i3, cacVar);
    }

    @Override
    public final void b(o58 o58Var, int i, int i2) {
        dac dacVar = this.e;
        String str = nkc.a;
        dacVar.e(i, o58Var);
    }

    @Override
    public final int c(g93 g93Var, int i, boolean z) {
        dac dacVar = this.e;
        String str = nkc.a;
        return dacVar.f(g93Var, i, z);
    }

    @Override
    public final void e(int i, o58 o58Var) {
        gwb.b(this, o58Var, i);
    }

    @Override
    public final int f(g93 g93Var, int i, boolean z) {
        return c(g93Var, i, z);
    }

    @Override
    public final void g(sr4 sr4Var) {
        sr4 sr4Var2 = this.b;
        if (sr4Var2 != null) {
            sr4Var = sr4Var.d(sr4Var2);
        }
        this.d = sr4Var;
        dac dacVar = this.e;
        String str = nkc.a;
        dacVar.g(sr4Var);
    }

    @Override
    public final void d(long j) {
    }
}

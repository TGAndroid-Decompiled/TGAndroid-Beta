package defpackage;
public final class k61 implements llc {
    public final int a;
    public final gx4 b;
    public final jv3 c = new jv3();
    public gx4 d;
    public llc e;
    public long f;

    public k61(int i, int i2, gx4 gx4Var) {
        this.a = i2;
        this.b = gx4Var;
    }

    @Override
    public final void a(long j, int i, int i2, int i3, klc klcVar) {
        long j2 = this.f;
        if (j2 != -9223372036854775807L && j >= j2) {
            this.e = this.c;
        }
        llc llcVar = this.e;
        String str = swc.a;
        llcVar.a(j, i, i2, i3, klcVar);
    }

    @Override
    public final void b(yd8 yd8Var, int i, int i2) {
        llc llcVar = this.e;
        String str = swc.a;
        llcVar.e(i, yd8Var);
    }

    @Override
    public final int c(cc3 cc3Var, int i, boolean z) {
        llc llcVar = this.e;
        String str = swc.a;
        return llcVar.f(cc3Var, i, z);
    }

    @Override
    public final void e(int i, yd8 yd8Var) {
        bxb.e(this, yd8Var, i);
    }

    @Override
    public final int f(cc3 cc3Var, int i, boolean z) {
        return c(cc3Var, i, z);
    }

    @Override
    public final void g(gx4 gx4Var) {
        gx4 gx4Var2 = this.b;
        if (gx4Var2 != null) {
            gx4Var = gx4Var.e(gx4Var2);
        }
        this.d = gx4Var;
        llc llcVar = this.e;
        String str = swc.a;
        llcVar.g(gx4Var);
    }

    @Override
    public final void d(long j) {
    }
}

package defpackage;
public final class n31 implements o4c {
    public final int a;
    public final ip4 b;
    public final zo3 c = new zo3();
    public ip4 d;
    public o4c e;
    public long f;

    public n31(int i, int i2, ip4 ip4Var) {
        this.a = i2;
        this.b = ip4Var;
    }

    @Override
    public final void a(long j, int i, int i2, int i3, n4c n4cVar) {
        long j2 = this.f;
        if (j2 != -9223372036854775807L && j >= j2) {
            this.e = this.c;
        }
        o4c o4cVar = this.e;
        String str = xec.a;
        o4cVar.a(j, i, i2, i3, n4cVar);
    }

    @Override
    public final void b(b08 b08Var, int i, int i2) {
        o4c o4cVar = this.e;
        String str = xec.a;
        o4cVar.e(i, b08Var);
    }

    @Override
    public final int c(i73 i73Var, int i, boolean z) {
        o4c o4cVar = this.e;
        String str = xec.a;
        return o4cVar.f(i73Var, i, z);
    }

    @Override
    public final void e(int i, b08 b08Var) {
        mqb.b(this, b08Var, i);
    }

    @Override
    public final int f(i73 i73Var, int i, boolean z) {
        return c(i73Var, i, z);
    }

    @Override
    public final void g(ip4 ip4Var) {
        ip4 ip4Var2 = this.b;
        if (ip4Var2 != null) {
            ip4Var = ip4Var.d(ip4Var2);
        }
        this.d = ip4Var;
        o4c o4cVar = this.e;
        String str = xec.a;
        o4cVar.g(ip4Var);
    }

    @Override
    public final void d(long j) {
    }
}

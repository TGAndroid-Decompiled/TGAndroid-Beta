package defpackage;
public final class l41 implements j9c {
    public final int a;
    public final mr4 b;
    public final rq3 c = new rq3();
    public mr4 d;
    public j9c e;
    public long f;

    public l41(int i, int i2, mr4 mr4Var) {
        this.a = i2;
        this.b = mr4Var;
    }

    @Override
    public final void a(long j, int i, int i2, int i3, i9c i9cVar) {
        long j2 = this.f;
        if (j2 != -9223372036854775807L && j >= j2) {
            this.e = this.c;
        }
        j9c j9cVar = this.e;
        String str = wjc.a;
        j9cVar.a(j, i, i2, i3, i9cVar);
    }

    @Override
    public final void b(l48 l48Var, int i, int i2) {
        j9c j9cVar = this.e;
        String str = wjc.a;
        j9cVar.e(i, l48Var);
    }

    @Override
    public final int c(y83 y83Var, int i, boolean z) {
        j9c j9cVar = this.e;
        String str = wjc.a;
        return j9cVar.f(y83Var, i, z);
    }

    @Override
    public final void e(int i, l48 l48Var) {
        wub.b(this, l48Var, i);
    }

    @Override
    public final int f(y83 y83Var, int i, boolean z) {
        return c(y83Var, i, z);
    }

    @Override
    public final void g(mr4 mr4Var) {
        mr4 mr4Var2 = this.b;
        if (mr4Var2 != null) {
            mr4Var = mr4Var.d(mr4Var2);
        }
        this.d = mr4Var;
        j9c j9cVar = this.e;
        String str = wjc.a;
        j9cVar.g(mr4Var);
    }

    @Override
    public final void d(long j) {
    }
}

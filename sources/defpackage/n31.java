package defpackage;
public final class n31 implements v5c {
    public final int a;
    public final np4 b;
    public final cp3 c = new cp3();
    public np4 d;
    public v5c e;
    public long f;

    public n31(int i, int i2, np4 np4Var) {
        this.a = i2;
        this.b = np4Var;
    }

    @Override
    public final void a(long j, int i, int i2, int i3, u5c u5cVar) {
        long j2 = this.f;
        if (j2 != -9223372036854775807L && j >= j2) {
            this.e = this.c;
        }
        v5c v5cVar = this.e;
        String str = egc.a;
        v5cVar.a(j, i, i2, i3, u5cVar);
    }

    @Override
    public final void b(i18 i18Var, int i, int i2) {
        v5c v5cVar = this.e;
        String str = egc.a;
        v5cVar.e(i, i18Var);
    }

    @Override
    public final int c(l73 l73Var, int i, boolean z) {
        v5c v5cVar = this.e;
        String str = egc.a;
        return v5cVar.f(l73Var, i, z);
    }

    @Override
    public final void e(int i, i18 i18Var) {
        irb.b(this, i18Var, i);
    }

    @Override
    public final int f(l73 l73Var, int i, boolean z) {
        return c(l73Var, i, z);
    }

    @Override
    public final void g(np4 np4Var) {
        np4 np4Var2 = this.b;
        if (np4Var2 != null) {
            np4Var = np4Var.d(np4Var2);
        }
        this.d = np4Var;
        v5c v5cVar = this.e;
        String str = egc.a;
        v5cVar.g(np4Var);
    }

    @Override
    public final void d(long j) {
    }
}

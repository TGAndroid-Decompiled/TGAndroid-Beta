package defpackage;
public final class gpa extends qh0 {
    public final int F;
    public final np4 G;
    public long H;
    public boolean I;

    public gpa(p83 p83Var, v83 v83Var, np4 np4Var, int i, Object obj, long j, long j2, long j3, int i2, np4 np4Var2) {
        super(p83Var, v83Var, np4Var, i, obj, j, j2, -9223372036854775807L, -9223372036854775807L, j3);
        this.F = i2;
        this.G = np4Var2;
    }

    @Override
    public final void a() {
        rv9[] rv9VarArr;
        v4b v4bVar = this.r;
        nz6 nz6Var = this.y;
        nz6Var.getClass();
        int i = 0;
        for (rv9 rv9Var : (rv9[]) nz6Var.c) {
            if (rv9Var.I != 0) {
                rv9Var.I = 0L;
                rv9Var.C = true;
            }
        }
        y4c Q = nz6Var.Q(this.F);
        Q.g(this.G);
        try {
            long open = v4bVar.open(this.b.b(this.H));
            if (open != -1) {
                open += this.H;
            }
            kc3 kc3Var = new kc3(v4bVar, this.H, open);
            while (true) {
                long j = this.H;
                if (i != -1) {
                    this.H = j + i;
                    i = Q.f(kc3Var, Integer.MAX_VALUE, true);
                } else {
                    Q.a(this.h, 1, (int) j, 0, null);
                    wje.a(v4bVar);
                    this.I = true;
                    return;
                }
            }
        } catch (Throwable th) {
            wje.a(v4bVar);
            throw th;
        }
    }

    @Override
    public final boolean d() {
        return this.I;
    }

    @Override
    public final void c() {
    }
}

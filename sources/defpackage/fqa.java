package defpackage;
public final class fqa extends pg0 {
    public final int F;
    public final np4 G;
    public long H;
    public boolean I;

    public fqa(t73 t73Var, z73 z73Var, np4 np4Var, int i, Object obj, long j, long j2, long j3, int i2, np4 np4Var2) {
        super(t73Var, z73Var, np4Var, i, obj, j, j2, -9223372036854775807L, -9223372036854775807L, j3);
        this.F = i2;
        this.G = np4Var2;
    }

    @Override
    public final void a() {
        pw9[] pw9VarArr;
        v5b v5bVar = this.r;
        uh2 uh2Var = this.y;
        uh2Var.getClass();
        int i = 0;
        for (pw9 pw9Var : (pw9[]) uh2Var.c) {
            if (pw9Var.I != 0) {
                pw9Var.I = 0L;
                pw9Var.C = true;
            }
        }
        v5c X = uh2Var.X(this.F);
        X.g(this.G);
        try {
            long open = v5bVar.open(this.b.b(this.H));
            if (open != -1) {
                open += this.H;
            }
            ob3 ob3Var = new ob3(v5bVar, this.H, open);
            while (true) {
                long j = this.H;
                if (i != -1) {
                    this.H = j + i;
                    i = X.f(ob3Var, Integer.MAX_VALUE, true);
                } else {
                    X.a(this.h, 1, (int) j, 0, null);
                    tle.a(v5bVar);
                    this.I = true;
                    return;
                }
            }
        } catch (Throwable th) {
            tle.a(v5bVar);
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

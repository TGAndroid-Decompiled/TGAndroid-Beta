package defpackage;
public final class csa extends oh0 {
    public final int F;
    public final er4 G;
    public long H;
    public boolean I;

    public csa(h93 h93Var, n93 n93Var, er4 er4Var, int i, Object obj, long j, long j2, long j3, int i2, er4 er4Var2) {
        super(h93Var, n93Var, er4Var, i, obj, j, j2, -9223372036854775807L, -9223372036854775807L, j3);
        this.F = i2;
        this.G = er4Var2;
    }

    @Override
    public final void a() {
        iy9[] iy9VarArr;
        u7b u7bVar = this.r;
        bj2 bj2Var = this.y;
        bj2Var.getClass();
        int i = 0;
        for (iy9 iy9Var : (iy9[]) bj2Var.c) {
            if (iy9Var.I != 0) {
                iy9Var.I = 0L;
                iy9Var.C = true;
            }
        }
        v7c R = bj2Var.R(this.F);
        R.g(this.G);
        try {
            long open = u7bVar.open(this.b.b(this.H));
            if (open != -1) {
                open += this.H;
            }
            cd3 cd3Var = new cd3(u7bVar, this.H, open);
            while (true) {
                long j = this.H;
                if (i != -1) {
                    this.H = j + i;
                    i = R.f(cd3Var, Integer.MAX_VALUE, true);
                } else {
                    R.a(this.h, 1, (int) j, 0, null);
                    boe.a(u7bVar);
                    this.I = true;
                    return;
                }
            }
        } catch (Throwable th) {
            boe.a(u7bVar);
            throw th;
        }
    }

    @Override
    public final boolean c() {
        return this.I;
    }

    @Override
    public final void e() {
    }
}

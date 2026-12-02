package defpackage;
public final class csa extends nh0 {
    public final int F;
    public final dr4 G;
    public long H;
    public boolean I;

    public csa(g93 g93Var, m93 m93Var, dr4 dr4Var, int i, Object obj, long j, long j2, long j3, int i2, dr4 dr4Var2) {
        super(g93Var, m93Var, dr4Var, i, obj, j, j2, -9223372036854775807L, -9223372036854775807L, j3);
        this.F = i2;
        this.G = dr4Var2;
    }

    @Override
    public final void a() {
        iy9[] iy9VarArr;
        u7b u7bVar = this.r;
        aj2 aj2Var = this.y;
        aj2Var.getClass();
        int i = 0;
        for (iy9 iy9Var : (iy9[]) aj2Var.c) {
            if (iy9Var.I != 0) {
                iy9Var.I = 0L;
                iy9Var.C = true;
            }
        }
        v7c R = aj2Var.R(this.F);
        R.g(this.G);
        try {
            long open = u7bVar.open(this.b.b(this.H));
            if (open != -1) {
                open += this.H;
            }
            bd3 bd3Var = new bd3(u7bVar, this.H, open);
            while (true) {
                long j = this.H;
                if (i != -1) {
                    this.H = j + i;
                    i = R.f(bd3Var, Integer.MAX_VALUE, true);
                } else {
                    R.a(this.h, 1, (int) j, 0, null);
                    coe.a(u7bVar);
                    this.I = true;
                    return;
                }
            }
        } catch (Throwable th) {
            coe.a(u7bVar);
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

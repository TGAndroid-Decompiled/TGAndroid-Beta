package defpackage;
public final class bsa extends nh0 {
    public final int F;
    public final cr4 G;
    public long H;
    public boolean I;

    public bsa(g93 g93Var, m93 m93Var, cr4 cr4Var, int i, Object obj, long j, long j2, long j3, int i2, cr4 cr4Var2) {
        super(g93Var, m93Var, cr4Var, i, obj, j, j2, -9223372036854775807L, -9223372036854775807L, j3);
        this.F = i2;
        this.G = cr4Var2;
    }

    @Override
    public final void a() {
        hy9[] hy9VarArr;
        t7b t7bVar = this.r;
        aj2 aj2Var = this.y;
        aj2Var.getClass();
        int i = 0;
        for (hy9 hy9Var : (hy9[]) aj2Var.c) {
            if (hy9Var.I != 0) {
                hy9Var.I = 0L;
                hy9Var.C = true;
            }
        }
        u7c R = aj2Var.R(this.F);
        R.g(this.G);
        try {
            long open = t7bVar.open(this.b.b(this.H));
            if (open != -1) {
                open += this.H;
            }
            bd3 bd3Var = new bd3(t7bVar, this.H, open);
            while (true) {
                long j = this.H;
                if (i != -1) {
                    this.H = j + i;
                    i = R.f(bd3Var, Integer.MAX_VALUE, true);
                } else {
                    R.a(this.h, 1, (int) j, 0, null);
                    boe.a(t7bVar);
                    this.I = true;
                    return;
                }
            }
        } catch (Throwable th) {
            boe.a(t7bVar);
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

package defpackage;
public final class ota extends oh0 {
    public final int F;
    public final mr4 G;
    public long H;
    public boolean I;

    public ota(g93 g93Var, m93 m93Var, mr4 mr4Var, int i, Object obj, long j, long j2, long j3, int i2, mr4 mr4Var2) {
        super(g93Var, m93Var, mr4Var, i, obj, j, j2, -9223372036854775807L, -9223372036854775807L, j3);
        this.F = i2;
        this.G = mr4Var2;
    }

    @Override
    public final void a() {
        pz9[] pz9VarArr;
        h9b h9bVar = this.r;
        aj2 aj2Var = this.y;
        aj2Var.getClass();
        int i = 0;
        for (pz9 pz9Var : (pz9[]) aj2Var.c) {
            if (pz9Var.I != 0) {
                pz9Var.I = 0L;
                pz9Var.C = true;
            }
        }
        j9c R = aj2Var.R(this.F);
        R.g(this.G);
        try {
            long open = h9bVar.open(this.b.b(this.H));
            if (open != -1) {
                open += this.H;
            }
            bd3 bd3Var = new bd3(h9bVar, this.H, open);
            while (true) {
                long j = this.H;
                if (i != -1) {
                    this.H = j + i;
                    i = R.f(bd3Var, Integer.MAX_VALUE, true);
                } else {
                    R.a(this.h, 1, (int) j, 0, null);
                    rpe.a(h9bVar);
                    this.I = true;
                    return;
                }
            }
        } catch (Throwable th) {
            rpe.a(h9bVar);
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

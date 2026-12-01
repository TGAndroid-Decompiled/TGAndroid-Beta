package defpackage;
public final class mra extends ah0 {
    public final int F;
    public final jq4 G;
    public long H;
    public boolean I;

    public mra(n83 n83Var, t83 t83Var, jq4 jq4Var, int i, Object obj, long j, long j2, long j3, int i2, jq4 jq4Var2) {
        super(n83Var, t83Var, jq4Var, i, obj, j, j2, -9223372036854775807L, -9223372036854775807L, j3);
        this.F = i2;
        this.G = jq4Var2;
    }

    @Override
    public final void a() {
        sx9[] sx9VarArr;
        b7b b7bVar = this.r;
        ni2 ni2Var = this.y;
        ni2Var.getClass();
        int i = 0;
        for (sx9 sx9Var : (sx9[]) ni2Var.c) {
            if (sx9Var.I != 0) {
                sx9Var.I = 0L;
                sx9Var.C = true;
            }
        }
        c7c R = ni2Var.R(this.F);
        R.g(this.G);
        try {
            long open = b7bVar.open(this.b.b(this.H));
            if (open != -1) {
                open += this.H;
            }
            ic3 ic3Var = new ic3(b7bVar, this.H, open);
            while (true) {
                long j = this.H;
                if (i != -1) {
                    this.H = j + i;
                    i = R.f(ic3Var, Integer.MAX_VALUE, true);
                } else {
                    R.a(this.h, 1, (int) j, 0, null);
                    dne.a(b7bVar);
                    this.I = true;
                    return;
                }
            }
        } catch (Throwable th) {
            dne.a(b7bVar);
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

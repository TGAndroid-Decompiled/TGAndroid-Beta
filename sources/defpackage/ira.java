package defpackage;
public final class ira extends ah0 {
    public final int F;
    public final jq4 G;
    public long H;
    public boolean I;

    public ira(n83 n83Var, t83 t83Var, jq4 jq4Var, int i, Object obj, long j, long j2, long j3, int i2, jq4 jq4Var2) {
        super(n83Var, t83Var, jq4Var, i, obj, j, j2, -9223372036854775807L, -9223372036854775807L, j3);
        this.F = i2;
        this.G = jq4Var2;
    }

    @Override
    public final void a() {
        ox9[] ox9VarArr;
        x6b x6bVar = this.r;
        ni2 ni2Var = this.y;
        ni2Var.getClass();
        int i = 0;
        for (ox9 ox9Var : (ox9[]) ni2Var.c) {
            if (ox9Var.I != 0) {
                ox9Var.I = 0L;
                ox9Var.C = true;
            }
        }
        x6c R = ni2Var.R(this.F);
        R.g(this.G);
        try {
            long open = x6bVar.open(this.b.b(this.H));
            if (open != -1) {
                open += this.H;
            }
            ic3 ic3Var = new ic3(x6bVar, this.H, open);
            while (true) {
                long j = this.H;
                if (i != -1) {
                    this.H = j + i;
                    i = R.f(ic3Var, Integer.MAX_VALUE, true);
                } else {
                    R.a(this.h, 1, (int) j, 0, null);
                    zme.a(x6bVar);
                    this.I = true;
                    return;
                }
            }
        } catch (Throwable th) {
            zme.a(x6bVar);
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

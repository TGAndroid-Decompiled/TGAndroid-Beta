package defpackage;
public final class lra extends ah0 {
    public final int F;
    public final kq4 G;
    public long H;
    public boolean I;

    public lra(n83 n83Var, t83 t83Var, kq4 kq4Var, int i, Object obj, long j, long j2, long j3, int i2, kq4 kq4Var2) {
        super(n83Var, t83Var, kq4Var, i, obj, j, j2, -9223372036854775807L, -9223372036854775807L, j3);
        this.F = i2;
        this.G = kq4Var2;
    }

    @Override
    public final void a() {
        rx9[] rx9VarArr;
        a7b a7bVar = this.r;
        ni2 ni2Var = this.y;
        ni2Var.getClass();
        int i = 0;
        for (rx9 rx9Var : (rx9[]) ni2Var.c) {
            if (rx9Var.I != 0) {
                rx9Var.I = 0L;
                rx9Var.C = true;
            }
        }
        a7c R = ni2Var.R(this.F);
        R.g(this.G);
        try {
            long open = a7bVar.open(this.b.b(this.H));
            if (open != -1) {
                open += this.H;
            }
            ic3 ic3Var = new ic3(a7bVar, this.H, open);
            while (true) {
                long j = this.H;
                if (i != -1) {
                    this.H = j + i;
                    i = R.f(ic3Var, Integer.MAX_VALUE, true);
                } else {
                    R.a(this.h, 1, (int) j, 0, null);
                    cne.a(a7bVar);
                    this.I = true;
                    return;
                }
            }
        } catch (Throwable th) {
            cne.a(a7bVar);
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

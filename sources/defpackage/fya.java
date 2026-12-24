package defpackage;
public final class fya extends zh0 {
    public final int F;
    public final is4 G;
    public long H;
    public boolean I;

    public fya(x93 x93Var, da3 da3Var, is4 is4Var, int i, Object obj, long j, long j2, long j3, int i2, is4 is4Var2) {
        super(x93Var, da3Var, is4Var, i, obj, j, j2, -9223372036854775807L, -9223372036854775807L, j3);
        this.F = i2;
        this.G = is4Var2;
    }

    @Override
    public final void a() {
        r3a[] r3aVarArr;
        udb udbVar = this.r;
        vj2 vj2Var = this.y;
        vj2Var.getClass();
        int i = 0;
        for (r3a r3aVar : (r3a[]) vj2Var.c) {
            if (r3aVar.I != 0) {
                r3aVar.I = 0L;
                r3aVar.C = true;
            }
        }
        wec c0 = vj2Var.c0(this.F);
        c0.g(this.G);
        try {
            long open = udbVar.open(this.b.b(this.H));
            if (open != -1) {
                open += this.H;
            }
            sd3 sd3Var = new sd3(udbVar, this.H, open);
            while (true) {
                long j = this.H;
                if (i != -1) {
                    this.H = j + i;
                    i = c0.f(sd3Var, Integer.MAX_VALUE, true);
                } else {
                    c0.a(this.h, 1, (int) j, 0, null);
                    pve.a(udbVar);
                    this.I = true;
                    return;
                }
            }
        } catch (Throwable th) {
            pve.a(udbVar);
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

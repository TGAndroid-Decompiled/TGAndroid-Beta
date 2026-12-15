package defpackage;
public final class awa extends zh0 {
    public final int F;
    public final fs4 G;
    public long H;
    public boolean I;

    public awa(ca3 ca3Var, ia3 ia3Var, fs4 fs4Var, int i, Object obj, long j, long j2, long j3, int i2, fs4 fs4Var2) {
        super(ca3Var, ia3Var, fs4Var, i, obj, j, j2, -9223372036854775807L, -9223372036854775807L, j3);
        this.F = i2;
        this.G = fs4Var2;
    }

    @Override
    public final void a() {
        s1a[] s1aVarArr;
        ubb ubbVar = this.r;
        vj2 vj2Var = this.y;
        vj2Var.getClass();
        int i = 0;
        for (s1a s1aVar : (s1a[]) vj2Var.c) {
            if (s1aVar.I != 0) {
                s1aVar.I = 0L;
                s1aVar.C = true;
            }
        }
        wbc P = vj2Var.P(this.F);
        P.g(this.G);
        try {
            long open = ubbVar.open(this.b.b(this.H));
            if (open != -1) {
                open += this.H;
            }
            yd3 yd3Var = new yd3(ubbVar, this.H, open);
            while (true) {
                long j = this.H;
                if (i != -1) {
                    this.H = j + i;
                    i = P.f(yd3Var, Integer.MAX_VALUE, true);
                } else {
                    P.a(this.h, 1, (int) j, 0, null);
                    gse.a(ubbVar);
                    this.I = true;
                    return;
                }
            }
        } catch (Throwable th) {
            gse.a(ubbVar);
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

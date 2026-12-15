package defpackage;
public final class gwa extends zh0 {
    public final int F;
    public final is4 G;
    public long H;
    public boolean I;

    public gwa(ca3 ca3Var, ia3 ia3Var, is4 is4Var, int i, Object obj, long j, long j2, long j3, int i2, is4 is4Var2) {
        super(ca3Var, ia3Var, is4Var, i, obj, j, j2, -9223372036854775807L, -9223372036854775807L, j3);
        this.F = i2;
        this.G = is4Var2;
    }

    @Override
    public final void a() {
        y1a[] y1aVarArr;
        acb acbVar = this.r;
        vj2 vj2Var = this.y;
        vj2Var.getClass();
        int i = 0;
        for (y1a y1aVar : (y1a[]) vj2Var.c) {
            if (y1aVar.I != 0) {
                y1aVar.I = 0L;
                y1aVar.C = true;
            }
        }
        hcc P = vj2Var.P(this.F);
        P.g(this.G);
        try {
            long open = acbVar.open(this.b.b(this.H));
            if (open != -1) {
                open += this.H;
            }
            yd3 yd3Var = new yd3(acbVar, this.H, open);
            while (true) {
                long j = this.H;
                if (i != -1) {
                    this.H = j + i;
                    i = P.f(yd3Var, Integer.MAX_VALUE, true);
                } else {
                    P.a(this.h, 1, (int) j, 0, null);
                    use.a(acbVar);
                    this.I = true;
                    return;
                }
            }
        } catch (Throwable th) {
            use.a(acbVar);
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

package defpackage;
public final class tpa extends ji0 {
    public final int I;
    public final qq4 J;
    public long K;
    public boolean L;

    public tpa(t73 t73Var, z73 z73Var, qq4 qq4Var, int i, Object obj, long j, long j2, long j3, int i2, qq4 qq4Var2) {
        super(t73Var, z73Var, qq4Var, i, obj, j, j2, -9223372036854775807L, -9223372036854775807L, j3);
        this.I = i2;
        this.J = qq4Var2;
    }

    @Override
    public final void a() {
        yw9[] yw9VarArr;
        w4b w4bVar = this.r;
        e17 e17Var = this.y;
        e17Var.getClass();
        int i = 0;
        for (yw9 yw9Var : (yw9[]) e17Var.c) {
            if (yw9Var.I != 0) {
                yw9Var.I = 0L;
                yw9Var.C = true;
            }
        }
        m8f F = e17Var.F(this.I);
        F.g(this.J);
        try {
            long open = w4bVar.open(this.b.b(this.K));
            if (open != -1) {
                open += this.K;
            }
            ec3 ec3Var = new ec3(w4bVar, this.K, open);
            while (true) {
                long j = this.K;
                if (i != -1) {
                    this.K = j + i;
                    i = F.f(ec3Var, Integer.MAX_VALUE, true);
                } else {
                    F.a(this.h, 1, (int) j, 0, null);
                    fsh.a(w4bVar);
                    this.L = true;
                    return;
                }
            }
        } catch (Throwable th) {
            fsh.a(w4bVar);
            throw th;
        }
    }

    @Override
    public final boolean d() {
        return this.L;
    }

    @Override
    public final void b() {
    }
}

package defpackage;
public final class c4b extends li0 {
    public final int I;
    public final ew4 J;
    public long K;
    public boolean L;

    public c4b(ib3 ib3Var, ob3 ob3Var, ew4 ew4Var, int i, Object obj, long j, long j2, long j3, int i2, ew4 ew4Var2) {
        super(ib3Var, ob3Var, ew4Var, i, obj, j, j2, -9223372036854775807L, -9223372036854775807L, j3);
        this.I = i2;
        this.J = ew4Var2;
    }

    @Override
    public final void a() {
        m9a[] m9aVarArr;
        sjb sjbVar = this.r;
        yk2 yk2Var = this.y;
        yk2Var.getClass();
        int i = 0;
        for (m9a m9aVar : (m9a[]) yk2Var.c) {
            if (m9aVar.I != 0) {
                m9aVar.I = 0L;
                m9aVar.C = true;
            }
        }
        rkc d0 = yk2Var.d0(this.I);
        d0.g(this.J);
        try {
            long open = sjbVar.open(this.b.b(this.K));
            if (open != -1) {
                open += this.K;
            }
            tf3 tf3Var = new tf3(sjbVar, this.K, open);
            while (true) {
                long j = this.K;
                if (i != -1) {
                    this.K = j + i;
                    i = d0.f(tf3Var, Integer.MAX_VALUE, true);
                } else {
                    d0.a(this.h, 1, (int) j, 0, null);
                    o3f.a(sjbVar);
                    this.L = true;
                    return;
                }
            }
        } catch (Throwable th) {
            o3f.a(sjbVar);
            throw th;
        }
    }

    @Override
    public final boolean c() {
        return this.L;
    }

    @Override
    public final void g() {
    }
}

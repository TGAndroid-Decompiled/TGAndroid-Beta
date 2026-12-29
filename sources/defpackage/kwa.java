package defpackage;
public final class kwa extends pi0 {
    public final int I;
    public final et4 J;
    public long K;
    public boolean L;

    public kwa(i93 i93Var, o93 o93Var, et4 et4Var, int i, Object obj, long j, long j2, long j3, int i2, et4 et4Var2) {
        super(i93Var, o93Var, et4Var, i, obj, j, j2, -9223372036854775807L, -9223372036854775807L, j3);
        this.I = i2;
        this.J = et4Var2;
    }

    @Override
    public final void a() {
        w2a[] w2aVarArr;
        vbb vbbVar = this.r;
        c57 c57Var = this.y;
        c57Var.getClass();
        int i = 0;
        for (w2a w2aVar : (w2a[]) c57Var.c) {
            if (w2aVar.I != 0) {
                w2aVar.I = 0L;
                w2aVar.C = true;
            }
        }
        e0f L = c57Var.L(this.I);
        L.g(this.J);
        try {
            long open = vbbVar.open(this.b.b(this.K));
            if (open != -1) {
                open += this.K;
            }
            td3 td3Var = new td3(vbbVar, this.K, open);
            while (true) {
                long j = this.K;
                if (i != -1) {
                    this.K = j + i;
                    i = L.f(td3Var, Integer.MAX_VALUE, true);
                } else {
                    L.a(this.h, 1, (int) j, 0, null);
                    zjh.a(vbbVar);
                    this.L = true;
                    return;
                }
            }
        } catch (Throwable th) {
            zjh.a(vbbVar);
            throw th;
        }
    }

    @Override
    public final boolean c() {
        return this.L;
    }

    @Override
    public final void e() {
    }
}

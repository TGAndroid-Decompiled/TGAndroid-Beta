package defpackage;
public final class ke2 implements cqc {
    public final g16 a;
    public final int b;
    public final long c;
    public final long d;
    public final zv1 e;
    public final k0c f;

    public ke2(g16 g16Var, int i, long j, long j2, zv1 zv1Var, k0c k0cVar) {
        this.a = g16Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.e = zv1Var;
        this.f = k0cVar;
    }

    @Override
    public final void a(Object obj) {
        Integer num = (Integer) obj;
        this.a.v();
        int intValue = num.intValue();
        int i = this.b;
        long j = this.c;
        long j2 = this.d;
        zv1 zv1Var = this.e;
        k0c k0cVar = this.f;
        if (intValue == 0) {
            if (pk7.u1(i).r2(j, j2, null)) {
                vy7.n(i).G(j, j2, false);
            }
            if (j41.a(zv1Var)) {
                j41.z(zv1Var, 4, num.intValue(), k0cVar).j();
                return;
            }
            return;
        }
        vy7.n(i).H(j, num.intValue(), j2);
        if (j41.a(zv1Var)) {
            j41.z(zv1Var, 5, num.intValue(), k0cVar).j();
        }
    }
}

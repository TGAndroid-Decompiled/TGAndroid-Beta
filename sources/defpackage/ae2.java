package defpackage;
public final class ae2 implements d8f {
    public final g16 a;
    public final int b;
    public final long c;
    public final long d;
    public final yv1 e;
    public final wie f;

    public ae2(g16 g16Var, int i, long j, long j2, yv1 yv1Var, wie wieVar) {
        this.a = g16Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.e = yv1Var;
        this.f = wieVar;
    }

    @Override
    public final void a(Object obj) {
        Integer num = (Integer) obj;
        this.a.v();
        int intValue = num.intValue();
        int i = this.b;
        long j = this.c;
        long j2 = this.d;
        yv1 yv1Var = this.e;
        wie wieVar = this.f;
        if (intValue == 0) {
            if (gj7.w1(i).t2(j, j2, null)) {
                xx7.n(i).G(j, j2, false);
            }
            if (u41.a(yv1Var)) {
                u41.z(yv1Var, 4, num.intValue(), wieVar).j();
                return;
            }
            return;
        }
        xx7.n(i).H(j, num.intValue(), j2);
        if (u41.a(yv1Var)) {
            u41.z(yv1Var, 5, num.intValue(), wieVar).j();
        }
    }
}

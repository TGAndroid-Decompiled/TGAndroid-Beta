package defpackage;
public final class be2 implements ubf {
    public final h16 a;
    public final int b;
    public final long c;
    public final long d;
    public final yv1 e;
    public final ule f;

    public be2(h16 h16Var, int i, long j, long j2, yv1 yv1Var, ule uleVar) {
        this.a = h16Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.e = yv1Var;
        this.f = uleVar;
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
        ule uleVar = this.f;
        if (intValue == 0) {
            if (mk7.w1(i).t2(j, j2, null)) {
                dz7.n(i).G(j, j2, false);
            }
            if (v41.a(yv1Var)) {
                v41.z(yv1Var, 4, num.intValue(), uleVar).j();
                return;
            }
            return;
        }
        dz7.n(i).H(j, num.intValue(), j2);
        if (v41.a(yv1Var)) {
            v41.z(yv1Var, 5, num.intValue(), uleVar).j();
        }
    }
}

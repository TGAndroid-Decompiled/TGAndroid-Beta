package defpackage;
public final class rg2 implements kyc {
    public final g76 a;
    public final int b;
    public final long c;
    public final long d;
    public final yx1 e;
    public final h8c f;

    public rg2(g76 g76Var, int i, long j, long j2, yx1 yx1Var, h8c h8cVar) {
        this.a = g76Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.e = yx1Var;
        this.f = h8cVar;
    }

    @Override
    public final void a(Object obj) {
        Integer num = (Integer) obj;
        this.a.v();
        int intValue = num.intValue();
        int i = this.b;
        long j = this.c;
        long j2 = this.d;
        yx1 yx1Var = this.e;
        h8c h8cVar = this.f;
        if (intValue == 0) {
            if (pq7.v1(i).s2(j, j2, null)) {
                h58.n(i).G(j, j2, false);
            }
            if (d61.a(yx1Var)) {
                d61.z(yx1Var, 4, num.intValue(), h8cVar).j();
                return;
            }
            return;
        }
        h58.n(i).H(j, num.intValue(), j2);
        if (d61.a(yx1Var)) {
            d61.z(yx1Var, 5, num.intValue(), h8cVar).j();
        }
    }
}

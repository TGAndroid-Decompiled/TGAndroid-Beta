package defpackage;
public final class ke2 implements cnc {
    public final v06 a;
    public final int b;
    public final long c;
    public final long d;
    public final gw1 e;
    public final cyb f;

    public ke2(v06 v06Var, int i, long j, long j2, gw1 gw1Var, cyb cybVar) {
        this.a = v06Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.e = gw1Var;
        this.f = cybVar;
    }

    @Override
    public final void a(Object obj) {
        Integer num = (Integer) obj;
        this.a.v();
        int intValue = num.intValue();
        int i = this.b;
        long j = this.c;
        long j2 = this.d;
        gw1 gw1Var = this.e;
        cyb cybVar = this.f;
        if (intValue == 0) {
            if (oj7.s1(i).p2(j, j2, null)) {
                sx7.n(i).G(j, j2, false);
            }
            if (m41.a(gw1Var)) {
                m41.z(gw1Var, 4, num.intValue(), cybVar).j();
                return;
            }
            return;
        }
        sx7.n(i).H(j, num.intValue(), j2);
        if (m41.a(gw1Var)) {
            m41.z(gw1Var, 5, num.intValue(), cybVar).j();
        }
    }
}

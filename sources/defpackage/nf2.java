package defpackage;
public final class nf2 implements yvc {
    public final y56 a;
    public final int b;
    public final long c;
    public final long d;
    public final zw1 e;
    public final f6c f;

    public nf2(y56 y56Var, int i, long j, long j2, zw1 zw1Var, f6c f6cVar) {
        this.a = y56Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.e = zw1Var;
        this.f = f6cVar;
    }

    @Override
    public final void a(Object obj) {
        Integer num = (Integer) obj;
        this.a.v();
        int intValue = num.intValue();
        int i = this.b;
        long j = this.c;
        long j2 = this.d;
        zw1 zw1Var = this.e;
        f6c f6cVar = this.f;
        if (intValue == 0) {
            if (ep7.s1(i).p2(j, j2, null)) {
                t38.n(i).G(j, j2, false);
            }
            if (d51.a(zw1Var)) {
                d51.z(zw1Var, 4, num.intValue(), f6cVar).j();
                return;
            }
            return;
        }
        t38.n(i).H(j, num.intValue(), j2);
        if (d51.a(zw1Var)) {
            d51.z(zw1Var, 5, num.intValue(), f6cVar).j();
        }
    }
}

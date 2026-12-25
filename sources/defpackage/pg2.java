package defpackage;
public final class pg2 implements cxc {
    public final d76 a;
    public final int b;
    public final long c;
    public final long d;
    public final wx1 e;
    public final z6c f;

    public pg2(d76 d76Var, int i, long j, long j2, wx1 wx1Var, z6c z6cVar) {
        this.a = d76Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.e = wx1Var;
        this.f = z6cVar;
    }

    @Override
    public final void a(Object obj) {
        Integer num = (Integer) obj;
        this.a.v();
        int intValue = num.intValue();
        int i = this.b;
        long j = this.c;
        long j2 = this.d;
        wx1 wx1Var = this.e;
        z6c z6cVar = this.f;
        if (intValue == 0) {
            if (cq7.w1(i).t2(j, j2, null)) {
                t48.n(i).G(j, j2, false);
            }
            if (b61.a(wx1Var)) {
                b61.z(wx1Var, 4, num.intValue(), z6cVar).j();
                return;
            }
            return;
        }
        t48.n(i).H(j, num.intValue(), j2);
        if (b61.a(wx1Var)) {
            b61.z(wx1Var, 5, num.intValue(), z6cVar).j();
        }
    }
}

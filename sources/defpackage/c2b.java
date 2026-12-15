package defpackage;
public final class c2b implements Runnable {
    public final byte a;
    public final s4b b;
    public final gw1 c;
    public final long d;

    public c2b(s4b s4bVar, gw1 gw1Var, long j, byte b) {
        this.a = b;
        this.b = s4bVar;
        this.c = gw1Var;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        gw1 gw1Var = this.c;
        s4b s4bVar = this.b;
        switch (b) {
            case 0:
                e41 I = m41.b0(gw1Var).I(2131624029, hi6.M0(2131749834, null), bm.V2(hi6.a0(null, null, 2131749835, s4bVar.o1(), si3.s(j))));
                I.u = true;
                I.j();
                return;
            default:
                e41 I2 = m41.b0(gw1Var).I(2131624029, hi6.M0(2131749834, null), bm.V2(hi6.a0(null, null, 2131749835, s4bVar.o1(), si3.s(j))));
                I2.u = true;
                I2.j();
                return;
        }
    }
}

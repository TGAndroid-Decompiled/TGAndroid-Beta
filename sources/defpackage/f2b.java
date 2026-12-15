package defpackage;
public final class f2b implements Runnable {
    public final byte a;
    public final v4b b;
    public final gw1 c;
    public final long d;

    public f2b(v4b v4bVar, gw1 gw1Var, long j, byte b) {
        this.a = b;
        this.b = v4bVar;
        this.c = gw1Var;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        gw1 gw1Var = this.c;
        v4b v4bVar = this.b;
        switch (b) {
            case 0:
                e41 I = m41.b0(gw1Var).I(2131624029, ki6.M0(2131749834, null), bm.V2(ki6.a0(null, null, 2131749835, v4bVar.o1(), si3.s(j))));
                I.u = true;
                I.j();
                return;
            default:
                e41 I2 = m41.b0(gw1Var).I(2131624029, ki6.M0(2131749834, null), bm.V2(ki6.a0(null, null, 2131749835, v4bVar.o1(), si3.s(j))));
                I2.u = true;
                I2.j();
                return;
        }
    }
}

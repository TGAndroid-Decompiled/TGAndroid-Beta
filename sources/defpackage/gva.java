package defpackage;
public final class gva implements Runnable {
    public final byte a;
    public final sxa b;
    public final zv1 c;
    public final long d;

    public gva(sxa sxaVar, zv1 zv1Var, long j, byte b) {
        this.a = b;
        this.b = sxaVar;
        this.c = zv1Var;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        zv1 zv1Var = this.c;
        sxa sxaVar = this.b;
        switch (b) {
            case 0:
                v31 I = d41.b0(zv1Var).I(2131624029, nd6.M0(2131749811, null), hm.S2(nd6.a0(null, null, 2131749812, sxaVar.t1(), fh3.s(j))));
                I.u = true;
                I.j();
                return;
            default:
                v31 I2 = d41.b0(zv1Var).I(2131624029, nd6.M0(2131749811, null), hm.S2(nd6.a0(null, null, 2131749812, sxaVar.t1(), fh3.s(j))));
                I2.u = true;
                I2.j();
                return;
        }
    }
}

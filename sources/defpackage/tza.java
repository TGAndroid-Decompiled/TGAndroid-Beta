package defpackage;
public final class tza implements Runnable {
    public final byte a;
    public final d2b b;
    public final bw1 c;
    public final long d;

    public tza(d2b d2bVar, bw1 bw1Var, long j, byte b) {
        this.a = b;
        this.b = d2bVar;
        this.c = bw1Var;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        bw1 bw1Var = this.c;
        d2b d2bVar = this.b;
        switch (b) {
            case 0:
                u31 I = c41.b0(bw1Var).I(2131624029, ag6.M0(2131749835, null), pl.U2(ag6.a0(null, null, 2131749836, d2bVar.n1(), uh3.s(j))));
                I.u = true;
                I.j();
                return;
            default:
                u31 I2 = c41.b0(bw1Var).I(2131624029, ag6.M0(2131749835, null), pl.U2(ag6.a0(null, null, 2131749836, d2bVar.n1(), uh3.s(j))));
                I2.u = true;
                I2.j();
                return;
        }
    }
}

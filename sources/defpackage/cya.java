package defpackage;
public final class cya implements Runnable {
    public final byte a;
    public final p0b b;
    public final bw1 c;
    public final long d;

    public cya(p0b p0bVar, bw1 bw1Var, long j, byte b) {
        this.a = b;
        this.b = p0bVar;
        this.c = bw1Var;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        bw1 bw1Var = this.c;
        p0b p0bVar = this.b;
        switch (b) {
            case 0:
                t31 I = b41.b0(bw1Var).I(2131624029, of6.M0(2131749835, null), ol.T2(of6.a0(null, null, 2131749836, p0bVar.n1(), uh3.s(j))));
                I.u = true;
                I.j();
                return;
            default:
                t31 I2 = b41.b0(bw1Var).I(2131624029, of6.M0(2131749835, null), ol.T2(of6.a0(null, null, 2131749836, p0bVar.n1(), uh3.s(j))));
                I2.u = true;
                I2.j();
                return;
        }
    }
}

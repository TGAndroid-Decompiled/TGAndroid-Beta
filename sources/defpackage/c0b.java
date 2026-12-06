package defpackage;
public final class c0b implements Runnable {
    public final byte a;
    public final m2b b;
    public final gw1 c;
    public final long d;

    public c0b(m2b m2bVar, gw1 gw1Var, long j, byte b) {
        this.a = b;
        this.b = m2bVar;
        this.c = gw1Var;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        gw1 gw1Var = this.c;
        m2b m2bVar = this.b;
        switch (b) {
            case 0:
                z31 I = h41.b0(gw1Var).I(2131624029, fg6.M0(2131749836, null), ul.U2(fg6.a0(null, null, 2131749837, m2bVar.n1(), ai3.s(j))));
                I.u = true;
                I.j();
                return;
            default:
                z31 I2 = h41.b0(gw1Var).I(2131624029, fg6.M0(2131749836, null), ul.U2(fg6.a0(null, null, 2131749837, m2bVar.n1(), ai3.s(j))));
                I2.u = true;
                I2.j();
                return;
        }
    }
}

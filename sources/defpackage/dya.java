package defpackage;
public final class dya implements Runnable {
    public final byte a;
    public final q0b b;
    public final cw1 c;
    public final long d;

    public dya(q0b q0bVar, cw1 cw1Var, long j, byte b) {
        this.a = b;
        this.b = q0bVar;
        this.c = cw1Var;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        cw1 cw1Var = this.c;
        q0b q0bVar = this.b;
        switch (b) {
            case 0:
                u31 I = c41.b0(cw1Var).I(2131624029, qf6.M0(2131749835, null), pl.U2(qf6.a0(null, null, 2131749836, q0bVar.n1(), vh3.s(j))));
                I.u = true;
                I.j();
                return;
            default:
                u31 I2 = c41.b0(cw1Var).I(2131624029, qf6.M0(2131749835, null), pl.U2(qf6.a0(null, null, 2131749836, q0bVar.n1(), vh3.s(j))));
                I2.u = true;
                I2.j();
                return;
        }
    }
}

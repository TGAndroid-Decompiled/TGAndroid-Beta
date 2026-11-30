package defpackage;
public final class fwa implements Runnable {
    public final byte a;
    public final sya b;
    public final cv1 c;
    public final long d;

    public fwa(sya syaVar, cv1 cv1Var, long j, byte b) {
        this.a = b;
        this.b = syaVar;
        this.c = cv1Var;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        cv1 cv1Var = this.c;
        sya syaVar = this.b;
        switch (b) {
            case 0:
                w21 I = e31.b0(cv1Var).I(2131624029, xd6.M0(2131749835, null), hl.T2(xd6.a0(null, null, 2131749836, syaVar.t1(), ig3.s(j))));
                I.u = true;
                I.j();
                return;
            default:
                w21 I2 = e31.b0(cv1Var).I(2131624029, xd6.M0(2131749835, null), hl.T2(xd6.a0(null, null, 2131749836, syaVar.t1(), ig3.s(j))));
                I2.u = true;
                I2.j();
                return;
        }
    }
}

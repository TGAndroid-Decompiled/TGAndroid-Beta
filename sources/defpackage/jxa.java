package defpackage;
public final class jxa implements Runnable {
    public final byte a;
    public final wza b;
    public final ov1 c;
    public final long d;

    public jxa(wza wzaVar, ov1 ov1Var, long j, byte b) {
        this.a = b;
        this.b = wzaVar;
        this.c = ov1Var;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        ov1 ov1Var = this.c;
        wza wzaVar = this.b;
        switch (b) {
            case 0:
                h31 I = p31.b0(ov1Var).I(2131624029, ve6.M0(2131749835, null), gl.T2(ve6.a0(null, null, 2131749836, wzaVar.n1(), bh3.s(j))));
                I.u = true;
                I.j();
                return;
            default:
                h31 I2 = p31.b0(ov1Var).I(2131624029, ve6.M0(2131749835, null), gl.T2(ve6.a0(null, null, 2131749836, wzaVar.n1(), bh3.s(j))));
                I2.u = true;
                I2.j();
                return;
        }
    }
}

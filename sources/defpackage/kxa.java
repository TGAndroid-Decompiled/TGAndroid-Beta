package defpackage;
public final class kxa implements Runnable {
    public final byte a;
    public final xza b;
    public final ov1 c;
    public final long d;

    public kxa(xza xzaVar, ov1 ov1Var, long j, byte b) {
        this.a = b;
        this.b = xzaVar;
        this.c = ov1Var;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        ov1 ov1Var = this.c;
        xza xzaVar = this.b;
        switch (b) {
            case 0:
                h31 I = p31.b0(ov1Var).I(2131624029, ue6.M0(2131749835, null), gl.T2(ue6.a0(null, null, 2131749836, xzaVar.n1(), bh3.s(j))));
                I.u = true;
                I.j();
                return;
            default:
                h31 I2 = p31.b0(ov1Var).I(2131624029, ue6.M0(2131749835, null), gl.T2(ue6.a0(null, null, 2131749836, xzaVar.n1(), bh3.s(j))));
                I2.u = true;
                I2.j();
                return;
        }
    }
}

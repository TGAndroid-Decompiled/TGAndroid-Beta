package defpackage;
public final class gxa implements Runnable {
    public final byte a;
    public final tza b;
    public final ov1 c;
    public final long d;

    public gxa(tza tzaVar, ov1 ov1Var, long j, byte b) {
        this.a = b;
        this.b = tzaVar;
        this.c = ov1Var;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        ov1 ov1Var = this.c;
        tza tzaVar = this.b;
        switch (b) {
            case 0:
                h31 I = p31.b0(ov1Var).I(2131624029, ue6.M0(2131749835, null), gl.T2(ue6.a0(null, null, 2131749836, tzaVar.n1(), bh3.s(j))));
                I.u = true;
                I.j();
                return;
            default:
                h31 I2 = p31.b0(ov1Var).I(2131624029, ue6.M0(2131749835, null), gl.T2(ue6.a0(null, null, 2131749836, tzaVar.n1(), bh3.s(j))));
                I2.u = true;
                I2.j();
                return;
        }
    }
}

package defpackage;
public final class sva implements Runnable {
    public final byte a;
    public final zxa b;
    public final wu1 c;
    public final long d;

    public sva(zxa zxaVar, wu1 wu1Var, long j, byte b) {
        this.a = b;
        this.b = zxaVar;
        this.c = wu1Var;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        wu1 wu1Var = this.c;
        zxa zxaVar = this.b;
        switch (b) {
            case 0:
                c41 I = j41.b0(wu1Var).I(2131624029, rf6.M0(2131749763, null), pm.X2(rf6.a0(null, null, 2131749764, zxaVar.s1(), nth.s(j))));
                I.u = true;
                I.j();
                return;
            default:
                c41 I2 = j41.b0(wu1Var).I(2131624029, rf6.M0(2131749763, null), pm.X2(rf6.a0(null, null, 2131749764, zxaVar.s1(), nth.s(j))));
                I2.u = true;
                I2.j();
                return;
        }
    }
}

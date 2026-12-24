package defpackage;
public final class acb implements Runnable {
    public final byte a;
    public final meb b;
    public final yx1 c;
    public final long d;

    public acb(meb mebVar, yx1 yx1Var, long j, byte b) {
        this.a = b;
        this.b = mebVar;
        this.c = yx1Var;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        yx1 yx1Var = this.c;
        meb mebVar = this.b;
        switch (b) {
            case 0:
                w51 I = d61.b0(yx1Var).I(2131624029, xo6.M0(2131749764, null), cn.W2(xo6.a0(null, null, 2131749765, mebVar.r1(), km3.s(j))));
                I.u = true;
                I.j();
                return;
            default:
                w51 I2 = d61.b0(yx1Var).I(2131624029, xo6.M0(2131749764, null), cn.W2(xo6.a0(null, null, 2131749765, mebVar.r1(), km3.s(j))));
                I2.u = true;
                I2.j();
                return;
        }
    }
}

package defpackage;
public final class cbb implements Runnable {
    public final byte a;
    public final ndb b;
    public final wx1 c;
    public final long d;

    public cbb(ndb ndbVar, wx1 wx1Var, long j, byte b) {
        this.a = b;
        this.b = ndbVar;
        this.c = wx1Var;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        wx1 wx1Var = this.c;
        ndb ndbVar = this.b;
        switch (b) {
            case 0:
                u51 I = b61.b0(wx1Var).I(2131624029, uo6.M0(2131749763, null), cn.W2(uo6.a0(null, null, 2131749764, ndbVar.r1(), im3.s(j))));
                I.u = true;
                I.j();
                return;
            default:
                u51 I2 = b61.b0(wx1Var).I(2131624029, uo6.M0(2131749763, null), cn.W2(uo6.a0(null, null, 2131749764, ndbVar.r1(), im3.s(j))));
                I2.u = true;
                I2.j();
                return;
        }
    }
}

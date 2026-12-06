package defpackage;
public final class ip2 implements ak7 {
    public final byte a;
    public final wd b;
    public final long c;
    public final boolean d;
    public final ut7 e;

    public ip2(ut7 ut7Var, wd wdVar, long j, boolean z, byte b) {
        this.a = b;
        this.e = ut7Var;
        this.b = wdVar;
        this.c = j;
        this.d = z;
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        boolean z = this.d;
        long j2 = this.c;
        wd wdVar = this.b;
        ut7 ut7Var = this.e;
        switch (b) {
            case 0:
                lp2 lp2Var = (lp2) ut7Var;
                wdVar.dismiss();
                if (j != 0) {
                    lp2Var.b = -j;
                    lp2Var.c = lp2Var.getMessagesController().M0(Long.valueOf(j));
                    lp2Var.a0(j2, z);
                    return;
                }
                return;
            default:
                sq2 sq2Var = (sq2) ut7Var;
                wdVar.dismiss();
                if (j != 0) {
                    sq2Var.A0(qh7.s1(sq2Var.a).M0(Long.valueOf(j)), j2, z);
                    return;
                }
                return;
        }
    }
}

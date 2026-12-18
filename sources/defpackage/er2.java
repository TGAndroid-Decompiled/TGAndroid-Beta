package defpackage;
public final class er2 implements mr7 {
    public final byte a;
    public final ee b;
    public final long c;
    public final boolean d;
    public final r18 e;

    public er2(r18 r18Var, ee eeVar, long j, boolean z, byte b) {
        this.a = b;
        this.e = r18Var;
        this.b = eeVar;
        this.c = j;
        this.d = z;
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        boolean z = this.d;
        long j2 = this.c;
        ee eeVar = this.b;
        r18 r18Var = this.e;
        switch (b) {
            case 0:
                gr2 gr2Var = (gr2) r18Var;
                eeVar.dismiss();
                if (j != 0) {
                    gr2Var.b = -j;
                    gr2Var.c = gr2Var.getMessagesController().M0(Long.valueOf(j));
                    gr2Var.h0(j2, z);
                    return;
                }
                return;
            default:
                ns2 ns2Var = (ns2) r18Var;
                eeVar.dismiss();
                if (j != 0) {
                    ns2Var.A0(ep7.s1(ns2Var.a).M0(Long.valueOf(j)), j2, z);
                    return;
                }
                return;
        }
    }
}

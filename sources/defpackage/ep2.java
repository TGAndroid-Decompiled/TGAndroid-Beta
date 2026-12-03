package defpackage;
public final class ep2 implements jj7 {
    public final byte a;
    public final qd b;
    public final long c;
    public final boolean d;
    public final as7 e;

    public ep2(as7 as7Var, qd qdVar, long j, boolean z, byte b) {
        this.a = b;
        this.e = as7Var;
        this.b = qdVar;
        this.c = j;
        this.d = z;
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        boolean z = this.d;
        long j2 = this.c;
        qd qdVar = this.b;
        as7 as7Var = this.e;
        switch (b) {
            case 0:
                hp2 hp2Var = (hp2) as7Var;
                qdVar.dismiss();
                if (j != 0) {
                    hp2Var.b = -j;
                    hp2Var.c = hp2Var.getMessagesController().M0(Long.valueOf(j));
                    hp2Var.a0(j2, z);
                    return;
                }
                return;
            default:
                oq2 oq2Var = (oq2) as7Var;
                qdVar.dismiss();
                if (j != 0) {
                    oq2Var.A0(ah7.s1(oq2Var.a).M0(Long.valueOf(j)), j2, z);
                    return;
                }
                return;
        }
    }
}

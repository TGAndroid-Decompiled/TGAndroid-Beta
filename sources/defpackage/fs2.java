package defpackage;
public final class fs2 implements ks7 {
    public final byte a;
    public final ef b;
    public final long c;
    public final boolean d;
    public final r28 e;

    public fs2(r28 r28Var, ef efVar, long j, boolean z, byte b) {
        this.a = b;
        this.e = r28Var;
        this.b = efVar;
        this.c = j;
        this.d = z;
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        boolean z = this.d;
        long j2 = this.c;
        ef efVar = this.b;
        r28 r28Var = this.e;
        switch (b) {
            case 0:
                hs2 hs2Var = (hs2) r28Var;
                efVar.dismiss();
                if (j != 0) {
                    hs2Var.b = -j;
                    hs2Var.c = hs2Var.getMessagesController().O0(Long.valueOf(j));
                    hs2Var.h0(j2, z);
                    return;
                }
                return;
            default:
                ot2 ot2Var = (ot2) r28Var;
                efVar.dismiss();
                if (j != 0) {
                    ot2Var.B0(cq7.w1(ot2Var.a).O0(Long.valueOf(j)), j2, z);
                    return;
                }
                return;
        }
    }
}

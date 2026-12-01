package defpackage;
public final class qo2 implements qi7 {
    public final byte a;
    public final hd b;
    public final long c;
    public final boolean d;
    public final jr7 e;

    public qo2(jr7 jr7Var, hd hdVar, long j, boolean z, byte b) {
        this.a = b;
        this.e = jr7Var;
        this.b = hdVar;
        this.c = j;
        this.d = z;
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        boolean z = this.d;
        long j2 = this.c;
        hd hdVar = this.b;
        jr7 jr7Var = this.e;
        switch (b) {
            case 0:
                to2 to2Var = (to2) jr7Var;
                hdVar.dismiss();
                if (j != 0) {
                    to2Var.b = -j;
                    to2Var.c = to2Var.getMessagesController().M0(Long.valueOf(j));
                    to2Var.Z(j2, z);
                    return;
                }
                return;
            default:
                aq2 aq2Var = (aq2) jr7Var;
                hdVar.dismiss();
                if (j != 0) {
                    aq2Var.A0(fg7.s1(aq2Var.a).M0(Long.valueOf(j)), j2, z);
                    return;
                }
                return;
        }
    }
}

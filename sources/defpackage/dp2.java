package defpackage;
public final class dp2 implements ij7 {
    public final byte a;
    public final pd b;
    public final long c;
    public final boolean d;
    public final zr7 e;

    public dp2(zr7 zr7Var, pd pdVar, long j, boolean z, byte b) {
        this.a = b;
        this.e = zr7Var;
        this.b = pdVar;
        this.c = j;
        this.d = z;
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        boolean z = this.d;
        long j2 = this.c;
        pd pdVar = this.b;
        zr7 zr7Var = this.e;
        switch (b) {
            case 0:
                gp2 gp2Var = (gp2) zr7Var;
                pdVar.dismiss();
                if (j != 0) {
                    gp2Var.b = -j;
                    gp2Var.c = gp2Var.getMessagesController().M0(Long.valueOf(j));
                    gp2Var.a0(j2, z);
                    return;
                }
                return;
            default:
                nq2 nq2Var = (nq2) zr7Var;
                pdVar.dismiss();
                if (j != 0) {
                    nq2Var.A0(yg7.s1(nq2Var.a).M0(Long.valueOf(j)), j2, z);
                    return;
                }
                return;
        }
    }
}

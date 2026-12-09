package defpackage;
public final class np2 implements gl7 {
    public final byte a;
    public final de b;
    public final long c;
    public final boolean d;
    public final zu7 e;

    public np2(zu7 zu7Var, de deVar, long j, boolean z, byte b) {
        this.a = b;
        this.e = zu7Var;
        this.b = deVar;
        this.c = j;
        this.d = z;
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        boolean z = this.d;
        long j2 = this.c;
        de deVar = this.b;
        zu7 zu7Var = this.e;
        switch (b) {
            case 0:
                qp2 qp2Var = (qp2) zu7Var;
                deVar.dismiss();
                if (j != 0) {
                    qp2Var.b = -j;
                    qp2Var.c = qp2Var.getMessagesController().M0(Long.valueOf(j));
                    qp2Var.a0(j2, z);
                    return;
                }
                return;
            default:
                xq2 xq2Var = (xq2) zu7Var;
                deVar.dismiss();
                if (j != 0) {
                    xq2Var.A0(xi7.s1(xq2Var.a).M0(Long.valueOf(j)), j2, z);
                    return;
                }
                return;
        }
    }
}

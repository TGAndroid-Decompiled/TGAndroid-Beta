package defpackage;
public final class np2 implements tk7 {
    public final byte a;
    public final ce b;
    public final long c;
    public final boolean d;
    public final nu7 e;

    public np2(nu7 nu7Var, ce ceVar, long j, boolean z, byte b) {
        this.a = b;
        this.e = nu7Var;
        this.b = ceVar;
        this.c = j;
        this.d = z;
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        boolean z = this.d;
        long j2 = this.c;
        ce ceVar = this.b;
        nu7 nu7Var = this.e;
        switch (b) {
            case 0:
                pp2 pp2Var = (pp2) nu7Var;
                ceVar.dismiss();
                if (j != 0) {
                    pp2Var.b = -j;
                    pp2Var.c = pp2Var.getMessagesController().M0(Long.valueOf(j));
                    pp2Var.b0(j2, z);
                    return;
                }
                return;
            default:
                wq2 wq2Var = (wq2) nu7Var;
                ceVar.dismiss();
                if (j != 0) {
                    wq2Var.A0(li7.s1(wq2Var.a).M0(Long.valueOf(j)), j2, z);
                    return;
                }
                return;
        }
    }
}

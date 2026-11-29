package defpackage;
public final class uo2 implements ih7 {
    public final byte a;
    public final ie b;
    public final long c;
    public final boolean d;
    public final kp7 e;

    public uo2(kp7 kp7Var, ie ieVar, long j, boolean z, byte b) {
        this.a = b;
        this.e = kp7Var;
        this.b = ieVar;
        this.c = j;
        this.d = z;
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        boolean z = this.d;
        long j2 = this.c;
        ie ieVar = this.b;
        kp7 kp7Var = this.e;
        switch (b) {
            case 0:
                wo2 wo2Var = (wo2) kp7Var;
                ieVar.dismiss();
                if (j != 0) {
                    wo2Var.b = -j;
                    wo2Var.c = wo2Var.getMessagesController().N0(Long.valueOf(j));
                    wo2Var.a0(j2, z);
                    return;
                }
                return;
            default:
                dq2 dq2Var = (dq2) kp7Var;
                ieVar.dismiss();
                if (j != 0) {
                    dq2Var.G0(ye7.t1(dq2Var.a).N0(Long.valueOf(j)), j2, z);
                    return;
                }
                return;
        }
    }
}

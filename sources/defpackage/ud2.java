package defpackage;
public final class ud2 implements Runnable {
    public final byte a;
    public final ce2 b;
    public final long c;

    public ud2(ce2 ce2Var, long j, byte b) {
        this.a = b;
        this.b = ce2Var;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        ce2 ce2Var = this.b;
        switch (b) {
            case 0:
                ce2Var.n = j;
                ce2Var.r = true;
                ce2Var.k0();
                return;
            default:
                ce2Var.p0(j);
                return;
        }
    }
}

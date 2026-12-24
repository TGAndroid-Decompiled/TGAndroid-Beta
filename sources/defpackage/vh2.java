package defpackage;
public final class vh2 implements Runnable {
    public final byte a;
    public final di2 b;
    public final long c;

    public vh2(di2 di2Var, long j, byte b) {
        this.a = b;
        this.b = di2Var;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        di2 di2Var = this.b;
        switch (b) {
            case 0:
                di2Var.n = j;
                di2Var.r = true;
                di2Var.k0();
                return;
            default:
                di2Var.p0(j);
                return;
        }
    }
}

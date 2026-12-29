package defpackage;
public final class sy7 implements Runnable {
    public final byte a;
    public final dz7 b;
    public final long c;
    public final long d;

    public sy7(dz7 dz7Var, long j, long j2, byte b) {
        this.a = b;
        this.b = dz7Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        dz7 dz7Var = this.b;
        switch (b) {
            case 0:
                dz7Var.J = j2;
                dz7Var.K = j;
                return;
            default:
                dz7Var.i(j2, j);
                return;
        }
    }
}

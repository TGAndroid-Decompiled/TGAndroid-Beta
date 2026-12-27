package defpackage;
public final class r48 implements Runnable {
    public final byte a;
    public final c58 b;
    public final long c;
    public final long d;

    public r48(c58 c58Var, long j, long j2, byte b) {
        this.a = b;
        this.b = c58Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        c58 c58Var = this.b;
        switch (b) {
            case 0:
                c58Var.J = j2;
                c58Var.K = j;
                return;
            default:
                c58Var.i(j2, j);
                return;
        }
    }
}

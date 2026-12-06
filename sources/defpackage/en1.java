package defpackage;
public final class en1 implements Runnable {
    public final byte a;
    public final gw1 b;
    public final long c;
    public final long d;

    public en1(gw1 gw1Var, long j, long j2, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                gw1Var.U9(j2, j);
                return;
            default:
                gw1Var.s9(j2, j);
                return;
        }
    }
}

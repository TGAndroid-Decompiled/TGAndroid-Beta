package defpackage;
public final class to1 implements Runnable {
    public final byte a;
    public final rx1 b;
    public final long c;
    public final long d;

    public to1(rx1 rx1Var, long j, long j2, byte b) {
        this.a = b;
        this.b = rx1Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        rx1 rx1Var = this.b;
        switch (b) {
            case 0:
                rx1Var.fa(j2, j);
                return;
            default:
                rx1Var.D9(j2, j);
                return;
        }
    }
}

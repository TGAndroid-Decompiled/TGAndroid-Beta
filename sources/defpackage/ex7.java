package defpackage;
public final class ex7 implements Runnable {
    public final byte a;
    public final px7 b;
    public final long c;
    public final long d;

    public ex7(px7 px7Var, long j, long j2, byte b) {
        this.a = b;
        this.b = px7Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        px7 px7Var = this.b;
        switch (b) {
            case 0:
                px7Var.G = j2;
                px7Var.H = j;
                return;
            default:
                px7Var.i(j2, j);
                return;
        }
    }
}

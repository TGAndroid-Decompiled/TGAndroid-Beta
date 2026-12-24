package defpackage;
public final class ky7 implements Runnable {
    public final byte a;
    public final vy7 b;
    public final long c;
    public final long d;

    public ky7(vy7 vy7Var, long j, long j2, byte b) {
        this.a = b;
        this.b = vy7Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        vy7 vy7Var = this.b;
        switch (b) {
            case 0:
                vy7Var.G = j2;
                vy7Var.H = j;
                return;
            default:
                vy7Var.i(j2, j);
                return;
        }
    }
}

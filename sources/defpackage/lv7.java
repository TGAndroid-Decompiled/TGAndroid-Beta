package defpackage;
public final class lv7 implements Runnable {
    public final byte a;
    public final xv7 b;
    public final long c;
    public final long d;

    public lv7(xv7 xv7Var, long j, long j2, byte b) {
        this.a = b;
        this.b = xv7Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        xv7 xv7Var = this.b;
        switch (b) {
            case 0:
                xv7Var.G = j2;
                xv7Var.H = j;
                return;
            default:
                xv7Var.i(j2, j);
                return;
        }
    }
}

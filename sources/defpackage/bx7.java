package defpackage;
public final class bx7 implements Runnable {
    public final byte a;
    public final mx7 b;
    public final long c;
    public final long d;

    public bx7(mx7 mx7Var, long j, long j2, byte b) {
        this.a = b;
        this.b = mx7Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        mx7 mx7Var = this.b;
        switch (b) {
            case 0:
                mx7Var.G = j2;
                mx7Var.H = j;
                return;
            default:
                mx7Var.i(j2, j);
                return;
        }
    }
}

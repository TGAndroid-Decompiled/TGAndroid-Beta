package defpackage;
public final class hx7 implements Runnable {
    public final byte a;
    public final sx7 b;
    public final long c;
    public final long d;

    public hx7(sx7 sx7Var, long j, long j2, byte b) {
        this.a = b;
        this.b = sx7Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        sx7 sx7Var = this.b;
        switch (b) {
            case 0:
                sx7Var.G = j2;
                sx7Var.H = j;
                return;
            default:
                sx7Var.i(j2, j);
                return;
        }
    }
}

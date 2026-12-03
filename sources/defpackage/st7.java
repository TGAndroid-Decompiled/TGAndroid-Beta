package defpackage;
public final class st7 implements Runnable {
    public final byte a;
    public final eu7 b;
    public final long c;
    public final long d;

    public st7(eu7 eu7Var, long j, long j2, byte b) {
        this.a = b;
        this.b = eu7Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        eu7 eu7Var = this.b;
        switch (b) {
            case 0:
                eu7Var.G = j2;
                eu7Var.H = j;
                return;
            default:
                eu7Var.i(j2, j);
                return;
        }
    }
}

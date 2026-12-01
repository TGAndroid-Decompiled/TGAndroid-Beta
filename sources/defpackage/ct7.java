package defpackage;
public final class ct7 implements Runnable {
    public final byte a;
    public final ot7 b;
    public final long c;
    public final long d;

    public ct7(ot7 ot7Var, long j, long j2, byte b) {
        this.a = b;
        this.b = ot7Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        ot7 ot7Var = this.b;
        switch (b) {
            case 0:
                ot7Var.G = j2;
                ot7Var.H = j;
                return;
            default:
                ot7Var.i(j2, j);
                return;
        }
    }
}

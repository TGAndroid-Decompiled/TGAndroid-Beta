package defpackage;
public final class rq7 implements Runnable {
    public final byte a;
    public final dr7 b;
    public final long c;
    public final long d;

    public rq7(dr7 dr7Var, long j, long j2, byte b) {
        this.a = b;
        this.b = dr7Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        dr7 dr7Var = this.b;
        switch (b) {
            case 0:
                dr7Var.G = j2;
                dr7Var.H = j;
                return;
            default:
                dr7Var.i(j2, j);
                return;
        }
    }
}

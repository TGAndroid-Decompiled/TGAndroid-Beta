package defpackage;
public final class dt7 implements Runnable {
    public final byte a;
    public final pt7 b;
    public final long c;
    public final long d;

    public dt7(pt7 pt7Var, long j, long j2, byte b) {
        this.a = b;
        this.b = pt7Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        pt7 pt7Var = this.b;
        switch (b) {
            case 0:
                pt7Var.G = j2;
                pt7Var.H = j;
                return;
            default:
                pt7Var.i(j2, j);
                return;
        }
    }
}

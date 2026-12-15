package defpackage;
public final class fx7 implements Runnable {
    public final byte a;
    public final qx7 b;
    public final long c;
    public final long d;

    public fx7(qx7 qx7Var, long j, long j2, byte b) {
        this.a = b;
        this.b = qx7Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        qx7 qx7Var = this.b;
        switch (b) {
            case 0:
                qx7Var.G = j2;
                qx7Var.H = j;
                return;
            default:
                qx7Var.i(j2, j);
                return;
        }
    }
}

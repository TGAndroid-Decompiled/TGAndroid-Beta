package defpackage;
public final class ev7 implements Runnable {
    public final byte a;
    public final qv7 b;
    public final long c;
    public final long d;

    public ev7(qv7 qv7Var, long j, long j2, byte b) {
        this.a = b;
        this.b = qv7Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        qv7 qv7Var = this.b;
        switch (b) {
            case 0:
                qv7Var.G = j2;
                qv7Var.H = j;
                return;
            default:
                qv7Var.i(j2, j);
                return;
        }
    }
}

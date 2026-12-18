package defpackage;
public final class i38 implements Runnable {
    public final byte a;
    public final t38 b;
    public final long c;
    public final long d;

    public i38(t38 t38Var, long j, long j2, byte b) {
        this.a = b;
        this.b = t38Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        t38 t38Var = this.b;
        switch (b) {
            case 0:
                t38Var.J = j2;
                t38Var.K = j;
                return;
            default:
                t38Var.i(j2, j);
                return;
        }
    }
}

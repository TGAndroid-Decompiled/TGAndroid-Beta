package defpackage;
public final class i48 implements Runnable {
    public final byte a;
    public final t48 b;
    public final long c;
    public final long d;

    public i48(t48 t48Var, long j, long j2, byte b) {
        this.a = b;
        this.b = t48Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        t48 t48Var = this.b;
        switch (b) {
            case 0:
                t48Var.J = j2;
                t48Var.K = j;
                return;
            default:
                t48Var.i(j2, j);
                return;
        }
    }
}

package defpackage;
public final class qw7 implements Runnable {
    public final byte a;
    public final cx7 b;
    public final long c;
    public final long d;

    public qw7(cx7 cx7Var, long j, long j2, byte b) {
        this.a = b;
        this.b = cx7Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        cx7 cx7Var = this.b;
        switch (b) {
            case 0:
                cx7Var.G = j2;
                cx7Var.H = j;
                return;
            default:
                cx7Var.i(j2, j);
                return;
        }
    }
}

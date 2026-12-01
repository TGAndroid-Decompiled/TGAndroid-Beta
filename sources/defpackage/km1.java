package defpackage;
public final class km1 implements Runnable {
    public final byte a;
    public final ov1 b;
    public final long c;
    public final long d;

    public km1(ov1 ov1Var, long j, long j2, byte b) {
        this.a = b;
        this.b = ov1Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                ov1Var.U9(j2, j);
                return;
            default:
                ov1Var.s9(j2, j);
                return;
        }
    }
}

package defpackage;
public final class gn1 implements Runnable {
    public final byte a;
    public final hw1 b;
    public final long c;
    public final long d;

    public gn1(hw1 hw1Var, long j, long j2, byte b) {
        this.a = b;
        this.b = hw1Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        hw1 hw1Var = this.b;
        switch (b) {
            case 0:
                hw1Var.V9(j2, j);
                return;
            default:
                hw1Var.t9(j2, j);
                return;
        }
    }
}

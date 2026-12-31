package defpackage;
public final class qm1 implements Runnable {
    public final byte a;
    public final wu1 b;
    public final long c;
    public final long d;

    public qm1(wu1 wu1Var, long j, long j2, byte b) {
        this.a = b;
        this.b = wu1Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        wu1 wu1Var = this.b;
        switch (b) {
            case 0:
                wu1Var.fa(j2, j);
                return;
            default:
                wu1Var.D9(j2, j);
                return;
        }
    }
}

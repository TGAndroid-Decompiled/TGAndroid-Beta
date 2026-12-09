package defpackage;
public final class jn1 implements Runnable {
    public final byte a;
    public final kw1 b;
    public final long c;
    public final long d;

    public jn1(kw1 kw1Var, long j, long j2, byte b) {
        this.a = b;
        this.b = kw1Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        kw1 kw1Var = this.b;
        switch (b) {
            case 0:
                kw1Var.U9(j2, j);
                return;
            default:
                kw1Var.s9(j2, j);
                return;
        }
    }
}

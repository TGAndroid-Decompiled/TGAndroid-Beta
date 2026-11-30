package defpackage;
public final class bo2 implements Runnable {
    public final byte a;
    public final ho2 b;
    public final long c;

    public bo2(ho2 ho2Var, long j, byte b) {
        this.a = b;
        this.b = ho2Var;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        ho2 ho2Var = this.b;
        switch (b) {
            case 0:
                ho2Var.Z(j);
                return;
            default:
                ho2Var.presentFragment(cv1.fa(j));
                return;
        }
    }
}

package defpackage;
public final class hp2 implements Runnable {
    public final byte a;
    public final np2 b;
    public final long c;

    public hp2(np2 np2Var, long j, byte b) {
        this.a = b;
        this.b = np2Var;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        np2 np2Var = this.b;
        switch (b) {
            case 0:
                np2Var.a0(j);
                return;
            default:
                np2Var.presentFragment(bw1.ga(j));
                return;
        }
    }
}

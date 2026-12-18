package defpackage;
public final class hr2 implements Runnable {
    public final byte a;
    public final nr2 b;
    public final long c;

    public hr2(nr2 nr2Var, long j, byte b) {
        this.a = b;
        this.b = nr2Var;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        nr2 nr2Var = this.b;
        switch (b) {
            case 0:
                nr2Var.h0(j);
                return;
            default:
                nr2Var.presentFragment(zw1.ka(j));
                return;
        }
    }
}

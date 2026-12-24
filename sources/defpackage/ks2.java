package defpackage;
public final class ks2 implements Runnable {
    public final byte a;
    public final qs2 b;
    public final long c;

    public ks2(qs2 qs2Var, long j, byte b) {
        this.a = b;
        this.b = qs2Var;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        qs2 qs2Var = this.b;
        switch (b) {
            case 0:
                qs2Var.h0(j);
                return;
            default:
                qs2Var.presentFragment(yx1.na(j));
                return;
        }
    }
}

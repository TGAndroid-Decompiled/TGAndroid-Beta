package defpackage;
public final class is2 implements Runnable {
    public final byte a;
    public final os2 b;
    public final long c;

    public is2(os2 os2Var, long j, byte b) {
        this.a = b;
        this.b = os2Var;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        os2 os2Var = this.b;
        switch (b) {
            case 0:
                os2Var.h0(j);
                return;
            default:
                os2Var.presentFragment(wx1.oa(j));
                return;
        }
    }
}

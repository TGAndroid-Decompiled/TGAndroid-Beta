package defpackage;
public final class le2 implements Runnable {
    public final byte a;
    public final te2 b;
    public final long c;

    public le2(te2 te2Var, long j, byte b) {
        this.a = b;
        this.b = te2Var;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        te2 te2Var = this.b;
        switch (b) {
            case 0:
                te2Var.n = j;
                te2Var.r = true;
                te2Var.c0();
                return;
            default:
                te2Var.h0(j);
                return;
        }
    }
}

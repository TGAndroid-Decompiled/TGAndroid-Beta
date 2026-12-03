package defpackage;
public final class ip2 implements Runnable {
    public final byte a;
    public final op2 b;
    public final long c;

    public ip2(op2 op2Var, long j, byte b) {
        this.a = b;
        this.b = op2Var;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        op2 op2Var = this.b;
        switch (b) {
            case 0:
                op2Var.a0(j);
                return;
            default:
                op2Var.presentFragment(cw1.ga(j));
                return;
        }
    }
}

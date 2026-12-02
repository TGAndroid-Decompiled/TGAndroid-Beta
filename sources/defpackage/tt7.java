package defpackage;
public final class tt7 implements Runnable {
    public final byte a;
    public final fu7 b;
    public final long c;
    public final long d;

    public tt7(fu7 fu7Var, long j, long j2, byte b) {
        this.a = b;
        this.b = fu7Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        fu7 fu7Var = this.b;
        switch (b) {
            case 0:
                fu7Var.G = j2;
                fu7Var.H = j;
                return;
            default:
                fu7Var.i(j2, j);
                return;
        }
    }
}

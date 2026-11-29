package defpackage;
public final class oe2 implements Runnable {
    public final byte a;
    public final we2 b;
    public final long c;

    public oe2(we2 we2Var, long j, byte b) {
        this.a = b;
        this.b = we2Var;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        we2 we2Var = this.b;
        switch (b) {
            case 0:
                we2Var.n = j;
                we2Var.r = true;
                we2Var.d0();
                return;
            default:
                we2Var.i0(j);
                return;
        }
    }
}

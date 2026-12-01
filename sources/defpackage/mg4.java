package defpackage;
public final class mg4 implements Runnable {
    public final byte a;
    public final lh4 b;

    public mg4(lh4 lh4Var, byte b) {
        this.a = b;
        this.b = lh4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lh4 lh4Var = this.b;
        switch (b) {
            case 0:
                lh4Var.o0();
                return;
            default:
                lh4Var.n0();
                return;
        }
    }
}

package defpackage;
public final class ih4 implements Runnable {
    public final byte a;
    public final hi4 b;

    public ih4(hi4 hi4Var, byte b) {
        this.a = b;
        this.b = hi4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hi4 hi4Var = this.b;
        switch (b) {
            case 0:
                hi4Var.p0();
                return;
            default:
                hi4Var.o0();
                return;
        }
    }
}

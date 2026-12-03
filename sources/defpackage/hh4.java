package defpackage;
public final class hh4 implements Runnable {
    public final byte a;
    public final gi4 b;

    public hh4(gi4 gi4Var, byte b) {
        this.a = b;
        this.b = gi4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gi4 gi4Var = this.b;
        switch (b) {
            case 0:
                gi4Var.p0();
                return;
            default:
                gi4Var.o0();
                return;
        }
    }
}

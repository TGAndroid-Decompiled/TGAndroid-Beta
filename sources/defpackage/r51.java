package defpackage;
public final class r51 implements Runnable {
    public final byte a;
    public final y51 b;

    public r51(y51 y51Var, byte b) {
        this.a = b;
        this.b = y51Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y51 y51Var = this.b;
        switch (b) {
            case 0:
                y51Var.r0();
                return;
            case 1:
                y51Var.v0();
                return;
            default:
                r51 r51Var = y51Var.e;
                nm.r(r51Var);
                nm.i3(r51Var, 5000L);
                return;
        }
    }
}

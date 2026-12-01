package defpackage;
public final class rk7 implements Runnable {
    public final byte a;
    public final sk7 b;

    public rk7(sk7 sk7Var, byte b) {
        this.a = b;
        this.b = sk7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sk7 sk7Var = this.b;
        switch (b) {
            case 0:
                sk7Var.x();
                return;
            default:
                sk7Var.m(true);
                return;
        }
    }
}

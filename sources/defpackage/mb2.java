package defpackage;
public final class mb2 implements Runnable {
    public final byte a;
    public final nb2 b;

    public mb2(nb2 nb2Var, byte b) {
        this.a = b;
        this.b = nb2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nb2 nb2Var = this.b;
        switch (b) {
            case 0:
                nb2Var.y.d.Q = false;
                return;
            default:
                nb2Var.y.d.Q = false;
                return;
        }
    }
}

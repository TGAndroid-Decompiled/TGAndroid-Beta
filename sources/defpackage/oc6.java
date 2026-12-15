package defpackage;
public final class oc6 implements Runnable {
    public final byte a;
    public final sc6 b;

    public oc6(sc6 sc6Var, byte b) {
        this.a = b;
        this.b = sc6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sc6 sc6Var = this.b;
        switch (b) {
            case 0:
                sc6Var.b();
                return;
            case 1:
                sc6Var.v(new z0d(), false);
                return;
            default:
                sc6Var.c();
                return;
        }
    }
}

package defpackage;
public final class si8 implements Runnable {
    public final byte a;
    public final xi8 b;

    public si8(xi8 xi8Var, byte b) {
        this.a = b;
        this.b = xi8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xi8 xi8Var = this.b;
        switch (b) {
            case 0:
                xi8Var.c();
                return;
            default:
                xi8Var.e();
                return;
        }
    }
}

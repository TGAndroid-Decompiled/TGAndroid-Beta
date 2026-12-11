package defpackage;
public final class iu9 implements Runnable {
    public final byte a;
    public final ku9 b;

    public iu9(ku9 ku9Var, byte b) {
        this.a = b;
        this.b = ku9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ku9 ku9Var = this.b;
        switch (b) {
            case 0:
                ku9Var.g(false);
                return;
            default:
                ru7.f(ku9Var.c).k(313, new Object[0]);
                return;
        }
    }
}

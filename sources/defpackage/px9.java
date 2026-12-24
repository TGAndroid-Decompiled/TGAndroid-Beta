package defpackage;
public final class px9 implements Runnable {
    public final byte a;
    public final rx9 b;

    public px9(rx9 rx9Var, byte b) {
        this.a = b;
        this.b = rx9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rx9 rx9Var = this.b;
        switch (b) {
            case 0:
                rx9Var.g(false);
                return;
            default:
                xw7.f(rx9Var.c).k(316, new Object[0]);
                return;
        }
    }
}

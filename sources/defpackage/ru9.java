package defpackage;
public final class ru9 implements Runnable {
    public final byte a;
    public final tu9 b;

    public ru9(tu9 tu9Var, byte b) {
        this.a = b;
        this.b = tu9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tu9 tu9Var = this.b;
        switch (b) {
            case 0:
                tu9Var.g(false);
                return;
            default:
                dv7.f(tu9Var.c).k(313, new Object[0]);
                return;
        }
    }
}

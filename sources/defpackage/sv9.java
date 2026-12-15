package defpackage;
public final class sv9 implements Runnable {
    public final byte a;
    public final uv9 b;

    public sv9(uv9 uv9Var, byte b) {
        this.a = b;
        this.b = uv9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uv9 uv9Var = this.b;
        switch (b) {
            case 0:
                uv9Var.g(false);
                return;
            default:
                sv7.f(uv9Var.c).k(313, new Object[0]);
                return;
        }
    }
}

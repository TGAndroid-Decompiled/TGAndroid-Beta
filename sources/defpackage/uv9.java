package defpackage;
public final class uv9 implements Runnable {
    public final byte a;
    public final wv9 b;

    public uv9(wv9 wv9Var, byte b) {
        this.a = b;
        this.b = wv9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wv9 wv9Var = this.b;
        switch (b) {
            case 0:
                wv9Var.g(false);
                return;
            default:
                uv7.f(wv9Var.c).k(313, new Object[0]);
                return;
        }
    }
}

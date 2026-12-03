package defpackage;
public final class fs9 implements Runnable {
    public final byte a;
    public final hs9 b;

    public fs9(hs9 hs9Var, byte b) {
        this.a = b;
        this.b = hs9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hs9 hs9Var = this.b;
        switch (b) {
            case 0:
                hs9Var.g(false);
                return;
            default:
                es7.f(hs9Var.c).k(311, new Object[0]);
                return;
        }
    }
}

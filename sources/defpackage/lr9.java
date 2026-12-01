package defpackage;
public final class lr9 implements Runnable {
    public final byte a;
    public final nr9 b;

    public lr9(nr9 nr9Var, byte b) {
        this.a = b;
        this.b = nr9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nr9 nr9Var = this.b;
        switch (b) {
            case 0:
                nr9Var.g(false);
                return;
            default:
                kr7.f(nr9Var.c).k(311, new Object[0]);
                return;
        }
    }
}

package defpackage;
public final class rv9 implements Runnable {
    public final byte a;
    public final tv9 b;

    public rv9(tv9 tv9Var, byte b) {
        this.a = b;
        this.b = tv9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tv9 tv9Var = this.b;
        switch (b) {
            case 0:
                tv9Var.g(false);
                return;
            default:
                rv7.f(tv9Var.c).k(313, new Object[0]);
                return;
        }
    }
}

package defpackage;
public final class mj0 implements Runnable {
    public final byte a;
    public final oj0 b;

    public mj0(oj0 oj0Var, byte b) {
        this.a = b;
        this.b = oj0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oj0 oj0Var = this.b;
        switch (b) {
            case 0:
                oj0Var.a(null, false);
                return;
            default:
                oj0Var.b(true);
                return;
        }
    }
}

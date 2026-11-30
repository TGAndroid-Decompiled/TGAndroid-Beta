package defpackage;
public final class bs5 implements Runnable {
    public final byte a;
    public final es5 b;

    public bs5(es5 es5Var, byte b) {
        this.a = b;
        this.b = es5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        es5 es5Var = this.b;
        switch (b) {
            case 0:
                w01 w01Var = es5Var.A;
                if (w01Var != null) {
                    es5Var.a.g(w01Var);
                    es5Var.A = null;
                    return;
                }
                return;
            default:
                es5Var.a(null, true, null);
                return;
        }
    }
}

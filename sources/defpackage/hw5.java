package defpackage;
public final class hw5 implements Runnable {
    public final byte a;
    public final kw5 b;

    public hw5(kw5 kw5Var, byte b) {
        this.a = b;
        this.b = kw5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kw5 kw5Var = this.b;
        switch (b) {
            case 0:
                e21 e21Var = kw5Var.A;
                if (e21Var != null) {
                    kw5Var.a.g(e21Var);
                    kw5Var.A = null;
                    return;
                }
                return;
            default:
                kw5Var.a(null, true, null);
                return;
        }
    }
}

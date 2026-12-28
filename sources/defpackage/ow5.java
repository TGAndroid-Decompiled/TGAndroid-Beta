package defpackage;
public final class ow5 implements Runnable {
    public final byte a;
    public final rw5 b;

    public ow5(rw5 rw5Var, byte b) {
        this.a = b;
        this.b = rw5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rw5 rw5Var = this.b;
        switch (b) {
            case 0:
                n21 n21Var = rw5Var.A;
                if (n21Var != null) {
                    rw5Var.a.g(n21Var);
                    rw5Var.A = null;
                    return;
                }
                return;
            default:
                rw5Var.a(null, true, null);
                return;
        }
    }
}

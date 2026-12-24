package defpackage;
public final class uw5 implements Runnable {
    public final byte a;
    public final xw5 b;

    public uw5(xw5 xw5Var, byte b) {
        this.a = b;
        this.b = xw5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xw5 xw5Var = this.b;
        switch (b) {
            case 0:
                b21 b21Var = xw5Var.A;
                if (b21Var != null) {
                    xw5Var.a.g(b21Var);
                    xw5Var.A = null;
                    return;
                }
                return;
            default:
                xw5Var.a(null, true, null);
                return;
        }
    }
}

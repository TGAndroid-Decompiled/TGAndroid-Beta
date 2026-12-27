package defpackage;
public final class e26 implements Runnable {
    public final byte a;
    public final h26 b;

    public e26(h26 h26Var, byte b) {
        this.a = b;
        this.b = h26Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        h26 h26Var = this.b;
        switch (b) {
            case 0:
                p31 p31Var = h26Var.A;
                if (p31Var != null) {
                    h26Var.a.g(p31Var);
                    h26Var.A = null;
                    return;
                }
                return;
            default:
                h26Var.a(null, true, null);
                return;
        }
    }
}

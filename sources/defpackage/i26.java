package defpackage;
public final class i26 implements Runnable {
    public final byte a;
    public final l26 b;

    public i26(l26 l26Var, byte b) {
        this.a = b;
        this.b = l26Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l26 l26Var = this.b;
        switch (b) {
            case 0:
                t31 t31Var = l26Var.A;
                if (t31Var != null) {
                    l26Var.a.g(t31Var);
                    l26Var.A = null;
                    return;
                }
                return;
            default:
                l26Var.a(null, true, null);
                return;
        }
    }
}

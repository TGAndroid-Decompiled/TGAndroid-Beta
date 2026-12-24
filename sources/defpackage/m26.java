package defpackage;
public final class m26 implements Runnable {
    public final byte a;
    public final p26 b;

    public m26(p26 p26Var, byte b) {
        this.a = b;
        this.b = p26Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        p26 p26Var = this.b;
        switch (b) {
            case 0:
                v31 v31Var = p26Var.A;
                if (v31Var != null) {
                    p26Var.a.g(v31Var);
                    p26Var.A = null;
                    return;
                }
                return;
            default:
                p26Var.a(null, true, null);
                return;
        }
    }
}

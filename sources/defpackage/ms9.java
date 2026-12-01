package defpackage;
public final class ms9 implements Runnable {
    public final byte a;
    public final ps9 b;

    public ms9(ps9 ps9Var, byte b) {
        this.a = b;
        this.b = ps9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ps9 ps9Var = this.b;
        switch (b) {
            case 0:
                if (ps9Var.W != 0) {
                    ps9Var.V = true;
                    return;
                }
                return;
            default:
                ps9Var.c();
                return;
        }
    }
}

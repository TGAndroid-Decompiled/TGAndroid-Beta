package defpackage;
public final class n38 implements Runnable {
    public final byte a;
    public final q38 b;

    public n38(q38 q38Var, byte b) {
        this.a = b;
        this.b = q38Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        q38 q38Var = this.b;
        switch (b) {
            case 0:
                q38Var.c = null;
                g88 g88Var = q38Var.a;
                if (g88Var != null) {
                    g88Var.x0();
                    return;
                }
                return;
            default:
                q38Var.b();
                return;
        }
    }
}

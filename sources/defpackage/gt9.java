package defpackage;
public final class gt9 implements Runnable {
    public final byte a;
    public final jt9 b;

    public gt9(jt9 jt9Var, byte b) {
        this.a = b;
        this.b = jt9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jt9 jt9Var = this.b;
        switch (b) {
            case 0:
                if (jt9Var.W != 0) {
                    jt9Var.V = true;
                    return;
                }
                return;
            default:
                jt9Var.c();
                return;
        }
    }
}

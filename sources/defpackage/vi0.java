package defpackage;
public final class vi0 implements Runnable {
    public final byte a;
    public final xi0 b;

    public vi0(xi0 xi0Var, byte b) {
        this.a = b;
        this.b = xi0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xi0 xi0Var = this.b;
        switch (b) {
            case 0:
                xi0Var.a(null, false);
                return;
            default:
                xi0Var.b(true);
                return;
        }
    }
}

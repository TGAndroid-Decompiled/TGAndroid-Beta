package defpackage;
public final class oo8 implements Runnable {
    public final byte a;
    public final ro8 b;

    public oo8(ro8 ro8Var, byte b) {
        this.a = b;
        this.b = ro8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ro8 ro8Var = this.b;
        switch (b) {
            case 0:
                ro8Var.a(true);
                return;
            default:
                ro8Var.d();
                return;
        }
    }
}

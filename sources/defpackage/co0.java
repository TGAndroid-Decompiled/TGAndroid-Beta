package defpackage;
public final class co0 implements Runnable {
    public final byte a;
    public final ro0 b;

    public co0(ro0 ro0Var, byte b) {
        this.a = b;
        this.b = ro0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ro0 ro0Var = this.b;
        switch (b) {
            case 0:
                ro0Var.a(null);
                return;
            default:
                pl.e3(new co0(ro0Var, (byte) 0));
                return;
        }
    }
}

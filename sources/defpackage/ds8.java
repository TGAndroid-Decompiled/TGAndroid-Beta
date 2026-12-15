package defpackage;
public final class ds8 implements Runnable {
    public final byte a;
    public final gs8 b;

    public ds8(gs8 gs8Var, byte b) {
        this.a = b;
        this.b = gs8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gs8 gs8Var = this.b;
        switch (b) {
            case 0:
                gs8Var.a(true);
                return;
            default:
                gs8Var.d();
                return;
        }
    }
}

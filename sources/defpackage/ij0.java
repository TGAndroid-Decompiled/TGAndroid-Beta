package defpackage;
public final class ij0 implements Runnable {
    public final byte a;
    public final kj0 b;

    public ij0(kj0 kj0Var, byte b) {
        this.a = b;
        this.b = kj0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kj0 kj0Var = this.b;
        switch (b) {
            case 0:
                kj0Var.a(null, false);
                return;
            default:
                kj0Var.b(true);
                return;
        }
    }
}

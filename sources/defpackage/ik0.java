package defpackage;
public final class ik0 implements Runnable {
    public final byte a;
    public final kk0 b;

    public ik0(kk0 kk0Var, byte b) {
        this.a = b;
        this.b = kk0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kk0 kk0Var = this.b;
        switch (b) {
            case 0:
                kk0Var.a(null, false);
                return;
            default:
                kk0Var.b(true);
                return;
        }
    }
}

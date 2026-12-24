package defpackage;
public final class gj6 implements Runnable {
    public final byte a;
    public final kj6 b;

    public gj6(kj6 kj6Var, byte b) {
        this.a = b;
        this.b = kj6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kj6 kj6Var = this.b;
        switch (b) {
            case 0:
                kj6Var.b();
                return;
            case 1:
                kj6Var.v(new ied(), false);
                return;
            default:
                kj6Var.c();
                return;
        }
    }
}

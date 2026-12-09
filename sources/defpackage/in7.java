package defpackage;
public final class in7 implements Runnable {
    public final byte a;
    public final kn7 b;

    public in7(kn7 kn7Var, byte b) {
        this.a = b;
        this.b = kn7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kn7 kn7Var = this.b;
        switch (b) {
            case 0:
                kn7Var.z();
                return;
            case 1:
                kn7Var.a();
                return;
            default:
                kn7Var.o(true);
                return;
        }
    }
}

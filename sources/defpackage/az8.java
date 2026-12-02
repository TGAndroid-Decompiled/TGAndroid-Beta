package defpackage;
public final class az8 implements Runnable {
    public final byte a;
    public final kz8 b;

    public az8(kz8 kz8Var, byte b) {
        this.a = b;
        this.b = kz8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kz8 kz8Var = this.b;
        switch (b) {
            case 0:
                kz8Var.b();
                return;
            case 1:
                kz8Var.c();
                return;
            case 2:
                kz8Var.f(false);
                return;
            default:
                kz8Var.d();
                return;
        }
    }
}

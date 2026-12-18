package defpackage;
public final class bn6 implements Runnable {
    public final byte a;
    public final t46 b;
    public final kn6 c;

    public bn6(t46 t46Var, kn6 kn6Var, byte b) {
        this.a = b;
        this.b = t46Var;
        this.c = kn6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kn6 kn6Var = this.c;
        t46 t46Var = this.b;
        switch (b) {
            case 0:
                t46Var.run();
                kn6Var.a();
                return;
            default:
                t46Var.run();
                kn6Var.a();
                return;
        }
    }
}

package defpackage;
public final class ku8 implements Runnable {
    public final byte a;
    public final ou8 b;

    public ku8(ou8 ou8Var, byte b) {
        this.a = b;
        this.b = ou8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ou8 ou8Var = this.b;
        switch (b) {
            case 0:
                ou8Var.d();
                return;
            default:
                ou8Var.f();
                return;
        }
    }
}

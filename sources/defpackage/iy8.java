package defpackage;
public final class iy8 implements Runnable {
    public final byte a;
    public final sy8 b;

    public iy8(sy8 sy8Var, byte b) {
        this.a = b;
        this.b = sy8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sy8 sy8Var = this.b;
        switch (b) {
            case 0:
                sy8Var.b();
                return;
            case 1:
                sy8Var.c();
                return;
            case 2:
                sy8Var.f(false);
                return;
            default:
                sy8Var.d();
                return;
        }
    }
}

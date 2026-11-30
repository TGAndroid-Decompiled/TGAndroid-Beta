package defpackage;
public final class fx8 implements Runnable {
    public final byte a;
    public final px8 b;

    public fx8(px8 px8Var, byte b) {
        this.a = b;
        this.b = px8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        px8 px8Var = this.b;
        switch (b) {
            case 0:
                px8Var.b();
                return;
            case 1:
                px8Var.c();
                return;
            case 2:
                px8Var.f(false);
                return;
            default:
                px8Var.d();
                return;
        }
    }
}

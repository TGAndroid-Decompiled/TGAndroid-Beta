package defpackage;
public final class jy8 implements Runnable {
    public final byte a;
    public final ty8 b;

    public jy8(ty8 ty8Var, byte b) {
        this.a = b;
        this.b = ty8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ty8 ty8Var = this.b;
        switch (b) {
            case 0:
                ty8Var.b();
                return;
            case 1:
                ty8Var.c();
                return;
            case 2:
                ty8Var.f(false);
                return;
            default:
                ty8Var.d();
                return;
        }
    }
}

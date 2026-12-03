package defpackage;
public final class pi8 implements Runnable {
    public final byte a;
    public final ti8 b;

    public pi8(ti8 ti8Var, byte b) {
        this.a = b;
        this.b = ti8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ti8 ti8Var = this.b;
        switch (b) {
            case 0:
                ti8Var.d();
                return;
            default:
                ti8Var.f();
                return;
        }
    }
}

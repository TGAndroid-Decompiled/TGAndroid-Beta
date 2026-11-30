package defpackage;
public final class ug8 implements Runnable {
    public final byte a;
    public final yg8 b;

    public ug8(yg8 yg8Var, byte b) {
        this.a = b;
        this.b = yg8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yg8 yg8Var = this.b;
        switch (b) {
            case 0:
                yg8Var.d();
                return;
            default:
                yg8Var.f();
                return;
        }
    }
}

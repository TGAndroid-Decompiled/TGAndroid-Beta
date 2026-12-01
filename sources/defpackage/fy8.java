package defpackage;
public final class fy8 implements Runnable {
    public final byte a;
    public final py8 b;

    public fy8(py8 py8Var, byte b) {
        this.a = b;
        this.b = py8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        py8 py8Var = this.b;
        switch (b) {
            case 0:
                py8Var.b();
                return;
            case 1:
                py8Var.c();
                return;
            case 2:
                py8Var.f(false);
                return;
            default:
                py8Var.d();
                return;
        }
    }
}

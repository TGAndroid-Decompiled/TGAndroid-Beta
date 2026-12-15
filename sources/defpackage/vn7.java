package defpackage;
public final class vn7 implements Runnable {
    public final byte a;
    public final xn7 b;

    public vn7(xn7 xn7Var, byte b) {
        this.a = b;
        this.b = xn7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xn7 xn7Var = this.b;
        switch (b) {
            case 0:
                xn7Var.A();
                return;
            case 1:
                xn7Var.a();
                return;
            default:
                xn7Var.p(true);
                return;
        }
    }
}

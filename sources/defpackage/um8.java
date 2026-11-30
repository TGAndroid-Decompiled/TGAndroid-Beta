package defpackage;
public final class um8 implements Runnable {
    public final byte a;
    public final xm8 b;

    public um8(xm8 xm8Var, byte b) {
        this.a = b;
        this.b = xm8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xm8 xm8Var = this.b;
        switch (b) {
            case 0:
                xm8Var.a(true);
                return;
            default:
                xm8Var.d();
                return;
        }
    }
}

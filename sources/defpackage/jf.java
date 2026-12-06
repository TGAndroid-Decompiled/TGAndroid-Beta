package defpackage;
public final class jf implements Runnable {
    public final byte a;
    public final xj7 b;

    public jf(xj7 xj7Var, byte b) {
        this.a = b;
        this.b = xj7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xj7 xj7Var = this.b;
        switch (b) {
            case 0:
                xj7Var.i(false);
                return;
            case 1:
                xj7Var.i(false);
                return;
            default:
                xj7Var.i(true);
                return;
        }
    }
}

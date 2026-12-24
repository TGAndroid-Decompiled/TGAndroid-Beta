package defpackage;
public final class ow7 implements Runnable {
    public final byte a;
    public final xw7 b;

    public ow7(xw7 xw7Var, byte b) {
        this.a = b;
        this.b = xw7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xw7 xw7Var = this.b;
        switch (b) {
            case 0:
            case 2:
                xw7Var.c();
                return;
            case 1:
                xw7Var.getClass();
                xw7Var.i = new ow7(xw7Var, (byte) 2);
                return;
            default:
                xw7Var.o();
                return;
        }
    }
}

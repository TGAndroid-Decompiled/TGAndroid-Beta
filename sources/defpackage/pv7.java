package defpackage;
public final class pv7 implements Runnable {
    public final byte a;
    public final yv7 b;

    public pv7(yv7 yv7Var, byte b) {
        this.a = b;
        this.b = yv7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yv7 yv7Var = this.b;
        switch (b) {
            case 0:
            case 2:
                yv7Var.c();
                return;
            case 1:
                yv7Var.getClass();
                yv7Var.i = new pv7(yv7Var, (byte) 2);
                return;
            default:
                yv7Var.o();
                return;
        }
    }
}

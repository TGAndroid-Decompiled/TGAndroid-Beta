package defpackage;
public final class uu7 implements Runnable {
    public final byte a;
    public final dv7 b;

    public uu7(dv7 dv7Var, byte b) {
        this.a = b;
        this.b = dv7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dv7 dv7Var = this.b;
        switch (b) {
            case 0:
            case 2:
                dv7Var.c();
                return;
            case 1:
                dv7Var.getClass();
                dv7Var.i = new uu7(dv7Var, (byte) 2);
                return;
            default:
                dv7Var.o();
                return;
        }
    }
}

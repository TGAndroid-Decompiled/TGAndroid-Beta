package defpackage;
public final class fr7 implements Runnable {
    public final byte a;
    public final or7 b;

    public fr7(or7 or7Var, byte b) {
        this.a = b;
        this.b = or7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        or7 or7Var = this.b;
        switch (b) {
            case 0:
            case 2:
                or7Var.c();
                return;
            case 1:
                or7Var.getClass();
                or7Var.i = new fr7(or7Var, (byte) 2);
                return;
            default:
                or7Var.o();
                return;
        }
    }
}

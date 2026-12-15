package defpackage;
public final class fv7 implements Runnable {
    public final byte a;
    public final ov7 b;

    public fv7(ov7 ov7Var, byte b) {
        this.a = b;
        this.b = ov7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ov7 ov7Var = this.b;
        switch (b) {
            case 0:
            case 2:
                ov7Var.c();
                return;
            case 1:
                ov7Var.getClass();
                ov7Var.i = new fv7(ov7Var, (byte) 2);
                return;
            default:
                ov7Var.o();
                return;
        }
    }
}

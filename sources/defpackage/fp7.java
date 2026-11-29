package defpackage;
public final class fp7 implements Runnable {
    public final byte a;
    public final op7 b;

    public fp7(op7 op7Var, byte b) {
        this.a = b;
        this.b = op7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        op7 op7Var = this.b;
        switch (b) {
            case 0:
            case 2:
                op7Var.c();
                return;
            case 1:
                op7Var.getClass();
                op7Var.i = new fp7(op7Var, (byte) 2);
                return;
            default:
                op7Var.o();
                return;
        }
    }
}

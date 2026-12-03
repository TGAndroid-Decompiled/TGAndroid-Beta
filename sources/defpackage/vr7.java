package defpackage;
public final class vr7 implements Runnable {
    public final byte a;
    public final es7 b;

    public vr7(es7 es7Var, byte b) {
        this.a = b;
        this.b = es7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        es7 es7Var = this.b;
        switch (b) {
            case 0:
            case 2:
                es7Var.c();
                return;
            case 1:
                es7Var.getClass();
                es7Var.i = new vr7(es7Var, (byte) 2);
                return;
            default:
                es7Var.o();
                return;
        }
    }
}

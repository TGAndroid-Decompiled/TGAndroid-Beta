package defpackage;
public final class v28 implements Runnable {
    public final byte a;
    public final e38 b;

    public v28(e38 e38Var, byte b) {
        this.a = b;
        this.b = e38Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e38 e38Var = this.b;
        switch (b) {
            case 0:
            case 2:
                e38Var.c();
                return;
            case 1:
                e38Var.getClass();
                e38Var.i = new v28(e38Var, (byte) 2);
                return;
            default:
                e38Var.o();
                return;
        }
    }
}

package defpackage;
public final class cq7 implements Runnable {
    public final byte a;
    public final lq7 b;

    public cq7(lq7 lq7Var, byte b) {
        this.a = b;
        this.b = lq7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lq7 lq7Var = this.b;
        switch (b) {
            case 0:
            case 2:
                lq7Var.c();
                return;
            case 1:
                lq7Var.getClass();
                lq7Var.i = new cq7(lq7Var, (byte) 2);
                return;
            default:
                lq7Var.o();
                return;
        }
    }
}

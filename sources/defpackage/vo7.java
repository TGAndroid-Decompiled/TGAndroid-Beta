package defpackage;
public final class vo7 implements Runnable {
    public final byte a;
    public final ep7 b;

    public vo7(ep7 ep7Var, byte b) {
        this.a = b;
        this.b = ep7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ep7 ep7Var = this.b;
        switch (b) {
            case 0:
            case 2:
                ep7Var.c();
                return;
            case 1:
                ep7Var.getClass();
                ep7Var.i = new vo7(ep7Var, (byte) 2);
                return;
            default:
                ep7Var.o();
                return;
        }
    }
}

package defpackage;
public final class iu7 implements Runnable {
    public final byte a;
    public final ru7 b;

    public iu7(ru7 ru7Var, byte b) {
        this.a = b;
        this.b = ru7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ru7 ru7Var = this.b;
        switch (b) {
            case 0:
            case 2:
                ru7Var.c();
                return;
            case 1:
                ru7Var.getClass();
                ru7Var.i = new iu7(ru7Var, (byte) 2);
                return;
            default:
                ru7Var.o();
                return;
        }
    }
}

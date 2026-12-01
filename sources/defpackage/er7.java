package defpackage;
public final class er7 implements Runnable {
    public final byte a;
    public final nr7 b;

    public er7(nr7 nr7Var, byte b) {
        this.a = b;
        this.b = nr7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nr7 nr7Var = this.b;
        switch (b) {
            case 0:
            case 2:
                nr7Var.c();
                return;
            case 1:
                nr7Var.getClass();
                nr7Var.i = new er7(nr7Var, (byte) 2);
                return;
            default:
                nr7Var.o();
                return;
        }
    }
}

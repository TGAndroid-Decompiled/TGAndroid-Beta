package defpackage;
public final class jv7 implements Runnable {
    public final byte a;
    public final sv7 b;

    public jv7(sv7 sv7Var, byte b) {
        this.a = b;
        this.b = sv7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sv7 sv7Var = this.b;
        switch (b) {
            case 0:
            case 2:
                sv7Var.c();
                return;
            case 1:
                sv7Var.getClass();
                sv7Var.i = new jv7(sv7Var, (byte) 2);
                return;
            default:
                sv7Var.o();
                return;
        }
    }
}

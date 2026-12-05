package defpackage;
public final class it7 implements Runnable {
    public final byte a;
    public final rt7 b;

    public it7(rt7 rt7Var, byte b) {
        this.a = b;
        this.b = rt7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rt7 rt7Var = this.b;
        switch (b) {
            case 0:
            case 2:
                rt7Var.c();
                return;
            case 1:
                rt7Var.getClass();
                rt7Var.i = new it7(rt7Var, (byte) 2);
                return;
            default:
                rt7Var.o();
                return;
        }
    }
}

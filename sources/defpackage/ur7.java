package defpackage;
public final class ur7 implements Runnable {
    public final byte a;
    public final ds7 b;

    public ur7(ds7 ds7Var, byte b) {
        this.a = b;
        this.b = ds7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ds7 ds7Var = this.b;
        switch (b) {
            case 0:
            case 2:
                ds7Var.c();
                return;
            case 1:
                ds7Var.getClass();
                ds7Var.i = new ur7(ds7Var, (byte) 2);
                return;
            default:
                ds7Var.o();
                return;
        }
    }
}

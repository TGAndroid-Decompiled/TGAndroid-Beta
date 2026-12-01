package defpackage;
public final class br7 implements Runnable {
    public final byte a;
    public final kr7 b;

    public br7(kr7 kr7Var, byte b) {
        this.a = b;
        this.b = kr7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kr7 kr7Var = this.b;
        switch (b) {
            case 0:
            case 2:
                kr7Var.c();
                return;
            case 1:
                kr7Var.getClass();
                kr7Var.i = new br7(kr7Var, (byte) 2);
                return;
            default:
                kr7Var.o();
                return;
        }
    }
}

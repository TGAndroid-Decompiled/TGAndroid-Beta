package defpackage;
public final class vm7 implements Runnable {
    public final byte a;
    public final xm7 b;

    public vm7(xm7 xm7Var, byte b) {
        this.a = b;
        this.b = xm7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xm7 xm7Var = this.b;
        switch (b) {
            case 0:
                xm7Var.z();
                return;
            case 1:
                xm7Var.a();
                return;
            default:
                xm7Var.o(true);
                return;
        }
    }
}

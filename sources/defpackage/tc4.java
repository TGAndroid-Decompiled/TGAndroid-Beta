package defpackage;
public final class tc4 implements Runnable {
    public final byte a;
    public final fd4 b;

    public tc4(fd4 fd4Var, byte b) {
        this.a = b;
        this.b = fd4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fd4 fd4Var = this.b;
        switch (b) {
            case 0:
                fd4Var.C();
                return;
            default:
                fd4Var.requestLayout();
                return;
        }
    }
}

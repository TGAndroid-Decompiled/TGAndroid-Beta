package defpackage;
public final class bx9 implements Runnable {
    public final byte a;
    public final ox9 b;
    public final Exception c;

    public bx9(ox9 ox9Var, Exception exc, byte b) {
        this.a = b;
        this.b = ox9Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        ox9 ox9Var = this.b;
        switch (b) {
            case 0:
                ox9Var.l(exc);
                return;
            case 1:
                ox9Var.l(exc);
                return;
            case 2:
                ox9Var.l(exc);
                return;
            default:
                ox9Var.l(exc);
                return;
        }
    }
}

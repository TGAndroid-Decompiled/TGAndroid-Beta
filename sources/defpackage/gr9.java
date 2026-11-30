package defpackage;
public final class gr9 implements Runnable {
    public final byte a;
    public final tr9 b;
    public final Exception c;

    public gr9(tr9 tr9Var, Exception exc, byte b) {
        this.a = b;
        this.b = tr9Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        tr9 tr9Var = this.b;
        switch (b) {
            case 0:
                tr9Var.h(exc);
                return;
            case 1:
                tr9Var.h(exc);
                return;
            case 2:
                tr9Var.h(exc);
                return;
            default:
                tr9Var.h(exc);
                return;
        }
    }
}

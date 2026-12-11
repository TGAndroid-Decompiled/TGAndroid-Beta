package defpackage;
public final class iw9 implements Runnable {
    public final byte a;
    public final ww9 b;
    public final Exception c;

    public iw9(ww9 ww9Var, Exception exc, byte b) {
        this.a = b;
        this.b = ww9Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        ww9 ww9Var = this.b;
        switch (b) {
            case 0:
                ww9Var.h(exc);
                return;
            case 1:
                ww9Var.h(exc);
                return;
            case 2:
                ww9Var.h(exc);
                return;
            default:
                ww9Var.h(exc);
                return;
        }
    }
}

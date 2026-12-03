package defpackage;
public final class fu9 implements Runnable {
    public final byte a;
    public final su9 b;
    public final Exception c;

    public fu9(su9 su9Var, Exception exc, byte b) {
        this.a = b;
        this.b = su9Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        su9 su9Var = this.b;
        switch (b) {
            case 0:
                su9Var.h(exc);
                return;
            case 1:
                su9Var.h(exc);
                return;
            case 2:
                su9Var.h(exc);
                return;
            default:
                su9Var.h(exc);
                return;
        }
    }
}

package defpackage;
public final class mt9 implements Runnable {
    public final byte a;
    public final zt9 b;
    public final Exception c;

    public mt9(zt9 zt9Var, Exception exc, byte b) {
        this.a = b;
        this.b = zt9Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        zt9 zt9Var = this.b;
        switch (b) {
            case 0:
                zt9Var.h(exc);
                return;
            case 1:
                zt9Var.h(exc);
                return;
            case 2:
                zt9Var.h(exc);
                return;
            default:
                zt9Var.h(exc);
                return;
        }
    }
}

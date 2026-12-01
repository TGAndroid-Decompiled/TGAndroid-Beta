package defpackage;
public final class qt9 implements Runnable {
    public final byte a;
    public final du9 b;
    public final Exception c;

    public qt9(du9 du9Var, Exception exc, byte b) {
        this.a = b;
        this.b = du9Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        du9 du9Var = this.b;
        switch (b) {
            case 0:
                du9Var.h(exc);
                return;
            case 1:
                du9Var.h(exc);
                return;
            case 2:
                du9Var.h(exc);
                return;
            default:
                du9Var.h(exc);
                return;
        }
    }
}

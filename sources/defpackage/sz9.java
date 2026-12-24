package defpackage;
public final class sz9 implements Runnable {
    public final byte a;
    public final k59 b;
    public final Exception c;

    public sz9(k59 k59Var, Exception exc, byte b) {
        this.a = b;
        this.b = k59Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        k59 k59Var = this.b;
        switch (b) {
            case 0:
                ((c0a) k59Var.b).h(exc);
                return;
            default:
                c0a c0aVar = (c0a) k59Var.b;
                c0aVar.m.a("recording segment interrupted in state=".concat(nu9.A(c0aVar.b0)), exc);
                int i = c0aVar.b0;
                if (i == 3) {
                    c0aVar.q();
                    return;
                } else if (i == 2) {
                    c0aVar.E = true;
                    return;
                } else {
                    return;
                }
        }
    }
}

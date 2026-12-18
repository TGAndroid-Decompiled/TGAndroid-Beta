package defpackage;
public final class g5a implements Runnable {
    public final byte a;
    public final pf9 b;
    public final Exception c;

    public g5a(pf9 pf9Var, Exception exc, byte b) {
        this.a = b;
        this.b = pf9Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        pf9 pf9Var = this.b;
        switch (b) {
            case 0:
                ((r5a) pf9Var.b).k(exc);
                return;
            default:
                r5a r5aVar = (r5a) pf9Var.b;
                r5aVar.o.a("recording segment interrupted in state=".concat(le9.B(r5aVar.k0)), exc);
                int i = r5aVar.k0;
                if (i == 3) {
                    r5aVar.w();
                    return;
                } else if (i == 2) {
                    r5aVar.I = true;
                    return;
                } else {
                    return;
                }
        }
    }
}

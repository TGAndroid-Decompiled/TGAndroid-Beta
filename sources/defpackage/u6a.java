package defpackage;
public final class u6a implements Runnable {
    public final byte a;
    public final zp8 b;
    public final Exception c;

    public u6a(zp8 zp8Var, Exception exc, byte b) {
        this.a = b;
        this.b = zp8Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        zp8 zp8Var = this.b;
        switch (b) {
            case 0:
                ((f7a) zp8Var.b).k(exc);
                return;
            default:
                f7a f7aVar = (f7a) zp8Var.b;
                f7aVar.o.a("recording segment interrupted in state=".concat(dg9.B(f7aVar.k0)), exc);
                int i = f7aVar.k0;
                if (i == 3) {
                    f7aVar.w();
                    return;
                } else if (i == 2) {
                    f7aVar.I = true;
                    return;
                } else {
                    return;
                }
        }
    }
}

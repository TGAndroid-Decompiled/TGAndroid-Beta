package defpackage;
public final class u5a implements Runnable {
    public final byte a;
    public final ap8 b;
    public final Exception c;

    public u5a(ap8 ap8Var, Exception exc, byte b) {
        this.a = b;
        this.b = ap8Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        ap8 ap8Var = this.b;
        switch (b) {
            case 0:
                f6a f6aVar = (f6a) ap8Var.b;
                f4a f4aVar = f6aVar.o;
                int i = f6aVar.l0;
                if (i == 3) {
                    f4aVar.a("recording segment failed", exc);
                    f6aVar.i0 = true;
                    f6aVar.x();
                    return;
                } else if (i == 2 && f6aVar.N > 0) {
                    f4aVar.a("resumed segment failed to start", exc);
                    f6aVar.i0 = true;
                    f6aVar.I = false;
                    f6aVar.F(4);
                    boolean b0 = f6aVar.l.b0();
                    f6aVar.J = b0;
                    if (!b0) {
                        f6aVar.f();
                        return;
                    }
                    return;
                } else if (i == 4 && f6aVar.i0) {
                    f4aVar.a("error while the failed segment stops", exc);
                    return;
                } else {
                    f6aVar.l(exc);
                    return;
                }
            default:
                f6a f6aVar2 = (f6a) ap8Var.b;
                f6aVar2.o.a("recording segment interrupted in state=".concat(hd9.B(f6aVar2.l0)), exc);
                int i2 = f6aVar2.l0;
                if (i2 == 3) {
                    f6aVar2.x();
                    return;
                } else if (i2 == 2) {
                    f6aVar2.I = true;
                    return;
                } else {
                    return;
                }
        }
    }
}

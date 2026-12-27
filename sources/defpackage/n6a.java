package defpackage;
public final class n6a implements Runnable {
    public final byte a;
    public final qs8 b;
    public final Exception c;

    public n6a(qs8 qs8Var, Exception exc, byte b) {
        this.a = b;
        this.b = qs8Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        qs8 qs8Var = this.b;
        switch (b) {
            case 0:
                y6a y6aVar = (y6a) qs8Var.b;
                z4a z4aVar = y6aVar.o;
                int i = y6aVar.l0;
                if (i == 3) {
                    z4aVar.a("recording segment failed", exc);
                    y6aVar.i0 = true;
                    y6aVar.x();
                    return;
                } else if (i == 2 && y6aVar.N > 0) {
                    z4aVar.a("resumed segment failed to start", exc);
                    y6aVar.i0 = true;
                    y6aVar.I = false;
                    y6aVar.F(4);
                    boolean b0 = y6aVar.l.b0();
                    y6aVar.J = b0;
                    if (!b0) {
                        y6aVar.f();
                        return;
                    }
                    return;
                } else if (i == 4 && y6aVar.i0) {
                    z4aVar.a("error while the failed segment stops", exc);
                    return;
                } else {
                    y6aVar.l(exc);
                    return;
                }
            default:
                y6a y6aVar2 = (y6a) qs8Var.b;
                y6aVar2.o.a("recording segment interrupted in state=".concat(de9.B(y6aVar2.l0)), exc);
                int i2 = y6aVar2.l0;
                if (i2 == 3) {
                    y6aVar2.x();
                    return;
                } else if (i2 == 2) {
                    y6aVar2.I = true;
                    return;
                } else {
                    return;
                }
        }
    }
}

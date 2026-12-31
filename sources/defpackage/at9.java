package defpackage;
public final class at9 implements Runnable {
    public final byte a;
    public final g88 b;
    public final Exception c;

    public at9(g88 g88Var, Exception exc, byte b) {
        this.a = b;
        this.b = g88Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        g88 g88Var = this.b;
        switch (b) {
            case 0:
                kt9 kt9Var = (kt9) g88Var.b;
                mr9 mr9Var = kt9Var.o;
                int i = kt9Var.l0;
                if (i == 3) {
                    mr9Var.a("recording segment failed", exc);
                    kt9Var.i0 = true;
                    kt9Var.x();
                    return;
                } else if (i == 2 && kt9Var.N > 0) {
                    mr9Var.a("resumed segment failed to start", exc);
                    kt9Var.i0 = true;
                    kt9Var.I = false;
                    kt9Var.F(4);
                    boolean b0 = kt9Var.l.b0();
                    kt9Var.J = b0;
                    if (!b0) {
                        kt9Var.f();
                        return;
                    }
                    return;
                } else if (i == 4 && kt9Var.i0) {
                    mr9Var.a("error while the failed segment stops", exc);
                    return;
                } else {
                    kt9Var.l(exc);
                    return;
                }
            default:
                kt9 kt9Var2 = (kt9) g88Var.b;
                kt9Var2.o.a("recording segment interrupted in state=".concat(dd8.B(kt9Var2.l0)), exc);
                int i2 = kt9Var2.l0;
                if (i2 == 3) {
                    kt9Var2.x();
                    return;
                } else if (i2 == 2) {
                    kt9Var2.I = true;
                    return;
                } else {
                    return;
                }
        }
    }
}

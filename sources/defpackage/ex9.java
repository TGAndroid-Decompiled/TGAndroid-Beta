package defpackage;
public final class ex9 implements Runnable {
    public final byte a;
    public final p77 b;
    public final Exception c;

    public ex9(p77 p77Var, Exception exc, byte b) {
        this.a = b;
        this.b = p77Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        p77 p77Var = this.b;
        switch (b) {
            case 0:
                ox9 ox9Var = (ox9) p77Var.b;
                rv9 rv9Var = ox9Var.o;
                int i = ox9Var.l0;
                if (i == 3) {
                    rv9Var.a("recording segment failed", exc);
                    ox9Var.i0 = true;
                    ox9Var.x();
                    return;
                } else if (i == 2 && ox9Var.N > 0) {
                    rv9Var.a("resumed segment failed to start", exc);
                    ox9Var.i0 = true;
                    ox9Var.I = false;
                    ox9Var.F(4);
                    boolean b0 = ox9Var.l.b0();
                    ox9Var.J = b0;
                    if (!b0) {
                        ox9Var.f();
                        return;
                    }
                    return;
                } else if (i == 4 && ox9Var.i0) {
                    rv9Var.a("error while the failed segment stops", exc);
                    return;
                } else {
                    ox9Var.l(exc);
                    return;
                }
            default:
                ox9 ox9Var2 = (ox9) p77Var.b;
                ox9Var2.o.a("recording segment interrupted in state=".concat(g59.B(ox9Var2.l0)), exc);
                int i2 = ox9Var2.l0;
                if (i2 == 3) {
                    ox9Var2.x();
                    return;
                } else if (i2 == 2) {
                    ox9Var2.I = true;
                    return;
                } else {
                    return;
                }
        }
    }
}

package defpackage;
public final class dy8 implements Runnable {
    public final byte a;
    public final hy8 b;

    public dy8(hy8 hy8Var, byte b) {
        this.a = b;
        this.b = hy8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hy8 hy8Var = this.b;
        switch (b) {
            case 0:
                if (!hy8Var.T && !hy8Var.S) {
                    hy8Var.a(1.0f);
                    return;
                }
                return;
            default:
                if (!hy8Var.T && !hy8Var.S) {
                    ul0.c(hy8Var.F, hy8Var.h);
                    hy8Var.G.d();
                    kuc kucVar = hy8Var.r;
                    dy8 dy8Var = new dy8(hy8Var, (byte) 0);
                    euc eucVar = kucVar.E;
                    if (eucVar != null) {
                        if (eucVar.b != null) {
                            dy8Var.run();
                            return;
                        } else {
                            eucVar.d = dy8Var;
                            return;
                        }
                    }
                    dy8Var.run();
                    return;
                }
                return;
        }
    }
}

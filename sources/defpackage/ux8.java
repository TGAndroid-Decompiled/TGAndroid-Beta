package defpackage;
public final class ux8 implements Runnable {
    public final byte a;
    public final yx8 b;

    public ux8(yx8 yx8Var, byte b) {
        this.a = b;
        this.b = yx8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yx8 yx8Var = this.b;
        switch (b) {
            case 0:
                if (!yx8Var.T && !yx8Var.S) {
                    yx8Var.a(1.0f);
                    return;
                }
                return;
            default:
                if (!yx8Var.T && !yx8Var.S) {
                    uk0.c(yx8Var.F, yx8Var.h);
                    yx8Var.G.d();
                    auc aucVar = yx8Var.r;
                    ux8 ux8Var = new ux8(yx8Var, (byte) 0);
                    utc utcVar = aucVar.E;
                    if (utcVar != null) {
                        if (utcVar.b != null) {
                            ux8Var.run();
                            return;
                        } else {
                            utcVar.d = ux8Var;
                            return;
                        }
                    }
                    ux8Var.run();
                    return;
                }
                return;
        }
    }
}

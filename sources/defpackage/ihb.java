package defpackage;
public final class ihb implements Runnable {
    public final byte a;
    public final xhb b;
    public final lp3 c;

    public ihb(xhb xhbVar, lp3 lp3Var, byte b) {
        this.a = b;
        this.b = xhbVar;
        this.c = lp3Var;
    }

    @Override
    public final void run() {
        Runnable runnable;
        byte b = this.a;
        lp3 lp3Var = this.c;
        xhb xhbVar = this.b;
        switch (b) {
            case 0:
                if (!xhbVar.h) {
                    xhbVar.f = lp3Var;
                    xhbVar.a();
                    Runnable runnable2 = xhbVar.e;
                    if (runnable2 != null) {
                        runnable2.run();
                        return;
                    }
                    return;
                }
                return;
            default:
                if (lp3Var != null) {
                    xhb.L = xhbVar.b;
                    xhb.M = lp3Var;
                }
                if (!xhbVar.h) {
                    xhbVar.f = lp3Var;
                    if (lp3Var != null && (runnable = xhbVar.e) != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}

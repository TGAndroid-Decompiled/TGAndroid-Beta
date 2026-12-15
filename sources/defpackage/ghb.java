package defpackage;
public final class ghb implements Runnable {
    public final byte a;
    public final vhb b;
    public final lp3 c;

    public ghb(vhb vhbVar, lp3 lp3Var, byte b) {
        this.a = b;
        this.b = vhbVar;
        this.c = lp3Var;
    }

    @Override
    public final void run() {
        Runnable runnable;
        byte b = this.a;
        lp3 lp3Var = this.c;
        vhb vhbVar = this.b;
        switch (b) {
            case 0:
                if (!vhbVar.h) {
                    vhbVar.f = lp3Var;
                    vhbVar.a();
                    Runnable runnable2 = vhbVar.e;
                    if (runnable2 != null) {
                        runnable2.run();
                        return;
                    }
                    return;
                }
                return;
            default:
                if (lp3Var != null) {
                    vhb.L = vhbVar.b;
                    vhb.M = lp3Var;
                }
                if (!vhbVar.h) {
                    vhbVar.f = lp3Var;
                    if (lp3Var != null && (runnable = vhbVar.e) != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}

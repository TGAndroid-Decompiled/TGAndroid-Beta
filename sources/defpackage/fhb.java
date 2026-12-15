package defpackage;
public final class fhb implements Runnable {
    public final byte a;
    public final shb b;
    public final lp3 c;

    public fhb(shb shbVar, lp3 lp3Var, byte b) {
        this.a = b;
        this.b = shbVar;
        this.c = lp3Var;
    }

    @Override
    public final void run() {
        Runnable runnable;
        byte b = this.a;
        lp3 lp3Var = this.c;
        shb shbVar = this.b;
        switch (b) {
            case 0:
                if (!shbVar.h) {
                    shbVar.f = lp3Var;
                    shbVar.a();
                    Runnable runnable2 = shbVar.e;
                    if (runnable2 != null) {
                        runnable2.run();
                        return;
                    }
                    return;
                }
                return;
            default:
                if (lp3Var != null) {
                    shb.K = shbVar.b;
                    shb.L = lp3Var;
                }
                if (!shbVar.h) {
                    shbVar.f = lp3Var;
                    if (lp3Var != null && (runnable = shbVar.e) != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}

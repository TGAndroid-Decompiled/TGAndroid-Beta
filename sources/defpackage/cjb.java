package defpackage;
public final class cjb implements Runnable {
    public final byte a;
    public final wjb b;
    public final ue3 c;

    public cjb(wjb wjbVar, ue3 ue3Var, byte b) {
        this.a = b;
        this.b = wjbVar;
        this.c = ue3Var;
    }

    @Override
    public final void run() {
        Runnable runnable;
        byte b = this.a;
        ue3 ue3Var = this.c;
        wjb wjbVar = this.b;
        switch (b) {
            case 0:
                if (!wjbVar.i) {
                    wjbVar.f = ue3Var;
                    wjbVar.a();
                    Runnable runnable2 = wjbVar.e;
                    if (runnable2 != null) {
                        runnable2.run();
                        return;
                    }
                    return;
                }
                return;
            default:
                if (ue3Var != null) {
                    wjb.M = wjbVar.b;
                    wjb.N = ue3Var;
                }
                if (!wjbVar.i) {
                    wjbVar.f = ue3Var;
                    if (ue3Var != null && (runnable = wjbVar.e) != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}

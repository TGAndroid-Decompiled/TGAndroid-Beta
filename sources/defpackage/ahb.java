package defpackage;
public final class ahb implements Runnable {
    public final byte a;
    public final uhb b;
    public final cl2 c;

    public ahb(uhb uhbVar, cl2 cl2Var, byte b) {
        this.a = b;
        this.b = uhbVar;
        this.c = cl2Var;
    }

    @Override
    public final void run() {
        Runnable runnable;
        byte b = this.a;
        cl2 cl2Var = this.c;
        uhb uhbVar = this.b;
        switch (b) {
            case 0:
                if (!uhbVar.i) {
                    uhbVar.f = cl2Var;
                    uhbVar.a();
                    Runnable runnable2 = uhbVar.e;
                    if (runnable2 != null) {
                        runnable2.run();
                        return;
                    }
                    return;
                }
                return;
            default:
                if (cl2Var != null) {
                    uhb.T = uhbVar.b;
                    uhb.U = cl2Var;
                }
                if (!uhbVar.i) {
                    uhbVar.f = cl2Var;
                    if (cl2Var != null && (runnable = uhbVar.e) != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}

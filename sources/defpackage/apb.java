package defpackage;
public final class apb implements Runnable {
    public final byte a;
    public final ppb b;
    public final re3 c;

    public apb(ppb ppbVar, re3 re3Var, byte b) {
        this.a = b;
        this.b = ppbVar;
        this.c = re3Var;
    }

    @Override
    public final void run() {
        Runnable runnable;
        byte b = this.a;
        re3 re3Var = this.c;
        ppb ppbVar = this.b;
        switch (b) {
            case 0:
                if (!ppbVar.h) {
                    ppbVar.f = re3Var;
                    ppbVar.a();
                    Runnable runnable2 = ppbVar.e;
                    if (runnable2 != null) {
                        runnable2.run();
                        return;
                    }
                    return;
                }
                return;
            default:
                if (re3Var != null) {
                    ppb.L = ppbVar.b;
                    ppb.M = re3Var;
                }
                if (!ppbVar.h) {
                    ppbVar.f = re3Var;
                    if (re3Var != null && (runnable = ppbVar.e) != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}

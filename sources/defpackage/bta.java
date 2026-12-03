package defpackage;
public final class bta implements Runnable {
    public final byte a;
    public final dta b;

    public bta(dta dtaVar, byte b) {
        this.a = b;
        this.b = dtaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dta dtaVar = this.b;
        switch (b) {
            case 0:
                dtaVar.W0 = false;
                if (!dtaVar.Z0 && dtaVar.X0) {
                    dtaVar.y(true);
                    return;
                }
                return;
            case 1:
                dtaVar.W0 = false;
                return;
            case 2:
                dtaVar.Z0 = false;
                if (!dtaVar.W0 && dtaVar.X0) {
                    dtaVar.y(true);
                    return;
                }
                return;
            default:
                dtaVar.Z0 = false;
                return;
        }
    }
}

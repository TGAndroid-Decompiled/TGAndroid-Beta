package defpackage;
public final class cta implements Runnable {
    public final byte a;
    public final eta b;

    public cta(eta etaVar, byte b) {
        this.a = b;
        this.b = etaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        eta etaVar = this.b;
        switch (b) {
            case 0:
                etaVar.W0 = false;
                if (!etaVar.Z0 && etaVar.X0) {
                    etaVar.y(true);
                    return;
                }
                return;
            case 1:
                etaVar.W0 = false;
                return;
            case 2:
                etaVar.Z0 = false;
                if (!etaVar.W0 && etaVar.X0) {
                    etaVar.y(true);
                    return;
                }
                return;
            default:
                etaVar.Z0 = false;
                return;
        }
    }
}

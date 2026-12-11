package defpackage;
public final class nva implements Runnable {
    public final byte a;
    public final pva b;

    public nva(pva pvaVar, byte b) {
        this.a = b;
        this.b = pvaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pva pvaVar = this.b;
        switch (b) {
            case 0:
                pvaVar.W0 = false;
                if (!pvaVar.Z0 && pvaVar.X0) {
                    pvaVar.y(true);
                    return;
                }
                return;
            case 1:
                pvaVar.W0 = false;
                return;
            case 2:
                pvaVar.Z0 = false;
                if (!pvaVar.W0 && pvaVar.X0) {
                    pvaVar.y(true);
                    return;
                }
                return;
            default:
                pvaVar.Z0 = false;
                return;
        }
    }
}

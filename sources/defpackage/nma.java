package defpackage;
public final class nma implements Runnable {
    public final byte a;
    public final oma b;

    public nma(oma omaVar, byte b) {
        this.a = b;
        this.b = omaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oma omaVar = this.b;
        switch (b) {
            case 0:
                if (omaVar.x) {
                    omaVar.d();
                    return;
                }
                return;
            default:
                omaVar.invalidateSelf();
                return;
        }
    }
}

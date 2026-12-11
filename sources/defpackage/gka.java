package defpackage;
public final class gka implements Runnable {
    public final byte a;
    public final hka b;

    public gka(hka hkaVar, byte b) {
        this.a = b;
        this.b = hkaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hka hkaVar = this.b;
        switch (b) {
            case 0:
                if (hkaVar.x) {
                    hkaVar.d();
                    return;
                }
                return;
            default:
                hkaVar.invalidateSelf();
                return;
        }
    }
}

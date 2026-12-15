package defpackage;
public final class qla implements Runnable {
    public final byte a;
    public final rla b;

    public qla(rla rlaVar, byte b) {
        this.a = b;
        this.b = rlaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rla rlaVar = this.b;
        switch (b) {
            case 0:
                if (rlaVar.x) {
                    rlaVar.d();
                    return;
                }
                return;
            default:
                rlaVar.invalidateSelf();
                return;
        }
    }
}

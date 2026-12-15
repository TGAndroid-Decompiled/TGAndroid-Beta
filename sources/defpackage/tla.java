package defpackage;
public final class tla implements Runnable {
    public final byte a;
    public final ula b;

    public tla(ula ulaVar, byte b) {
        this.a = b;
        this.b = ulaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ula ulaVar = this.b;
        switch (b) {
            case 0:
                if (ulaVar.x) {
                    ulaVar.d();
                    return;
                }
                return;
            default:
                ulaVar.invalidateSelf();
                return;
        }
    }
}

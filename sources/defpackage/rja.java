package defpackage;
public final class rja implements Runnable {
    public final byte a;
    public final sja b;

    public rja(sja sjaVar, byte b) {
        this.a = b;
        this.b = sjaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sja sjaVar = this.b;
        switch (b) {
            case 0:
                if (sjaVar.x) {
                    sjaVar.d();
                    return;
                }
                return;
            default:
                sjaVar.invalidateSelf();
                return;
        }
    }
}

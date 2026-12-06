package defpackage;
public final class ima implements Runnable {
    public final byte a;
    public final kma b;

    public ima(kma kmaVar, byte b) {
        this.a = b;
        this.b = kmaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kma kmaVar = this.b;
        switch (b) {
            case 0:
                kmaVar.post(new ima(kmaVar, (byte) 1));
                return;
            default:
                kmaVar.c0.N0 = true;
                kmaVar.I.clear();
                kmaVar.J.clear();
                kmaVar.K.clear();
                kmaVar.invalidate();
                return;
        }
    }
}

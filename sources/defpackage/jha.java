package defpackage;
public final class jha implements Runnable {
    public final byte a;
    public final kha b;

    public jha(kha khaVar, byte b) {
        this.a = b;
        this.b = khaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kha khaVar = this.b;
        switch (b) {
            case 0:
                if (khaVar.x) {
                    khaVar.d();
                    return;
                }
                return;
            default:
                khaVar.invalidateSelf();
                return;
        }
    }
}

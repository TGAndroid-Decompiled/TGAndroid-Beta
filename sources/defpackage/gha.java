package defpackage;
public final class gha implements Runnable {
    public final byte a;
    public final hha b;

    public gha(hha hhaVar, byte b) {
        this.a = b;
        this.b = hhaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hha hhaVar = this.b;
        switch (b) {
            case 0:
                if (hhaVar.x) {
                    hhaVar.d();
                    return;
                }
                return;
            default:
                hhaVar.invalidateSelf();
                return;
        }
    }
}

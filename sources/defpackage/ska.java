package defpackage;
public final class ska implements Runnable {
    public final byte a;
    public final tka b;

    public ska(tka tkaVar, byte b) {
        this.a = b;
        this.b = tkaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tka tkaVar = this.b;
        switch (b) {
            case 0:
                if (tkaVar.x) {
                    tkaVar.d();
                    return;
                }
                return;
            default:
                tkaVar.invalidateSelf();
                return;
        }
    }
}

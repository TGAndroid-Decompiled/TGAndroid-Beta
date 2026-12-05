package defpackage;
public final class szc implements Runnable {
    public final byte a;
    public final vzc b;

    public szc(vzc vzcVar, byte b) {
        this.a = b;
        this.b = vzcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vzc vzcVar = this.b;
        switch (b) {
            case 0:
                vzcVar.i();
                return;
            default:
                Runnable runnable = vzcVar.d0;
                vzcVar.d0 = null;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}

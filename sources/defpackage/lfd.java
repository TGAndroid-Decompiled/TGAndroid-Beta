package defpackage;
public final class lfd implements Runnable {
    public final byte a;
    public final ofd b;

    public lfd(ofd ofdVar, byte b) {
        this.a = b;
        this.b = ofdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ofd ofdVar = this.b;
        switch (b) {
            case 0:
                ofdVar.i();
                return;
            default:
                Runnable runnable = ofdVar.g0;
                ofdVar.g0 = null;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}

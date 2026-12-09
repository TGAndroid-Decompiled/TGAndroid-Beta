package defpackage;
public final class rzc implements Runnable {
    public final byte a;
    public final vzc b;

    public rzc(vzc vzcVar, byte b) {
        this.a = b;
        this.b = vzcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vzc vzcVar = this.b;
        switch (b) {
            case 0:
                vzcVar.performClick();
                return;
            default:
                vzcVar.h.invalidate();
                vzcVar.n.invalidate();
                vzcVar.e.invalidate();
                return;
        }
    }
}

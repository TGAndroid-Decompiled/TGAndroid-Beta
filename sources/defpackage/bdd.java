package defpackage;
public final class bdd implements Runnable {
    public final byte a;
    public final edd b;

    public bdd(edd eddVar, byte b) {
        this.a = b;
        this.b = eddVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        edd eddVar = this.b;
        switch (b) {
            case 0:
                eddVar.performClick();
                return;
            default:
                eddVar.h.invalidate();
                eddVar.n.invalidate();
                eddVar.e.invalidate();
                return;
        }
    }
}

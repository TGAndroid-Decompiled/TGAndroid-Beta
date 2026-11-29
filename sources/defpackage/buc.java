package defpackage;
public final class buc implements Runnable {
    public final byte a;
    public final euc b;

    public buc(euc eucVar, byte b) {
        this.a = b;
        this.b = eucVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        euc eucVar = this.b;
        switch (b) {
            case 0:
                eucVar.performClick();
                return;
            default:
                eucVar.h.invalidate();
                eucVar.n.invalidate();
                eucVar.e.invalidate();
                return;
        }
    }
}

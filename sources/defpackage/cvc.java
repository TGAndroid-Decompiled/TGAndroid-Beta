package defpackage;
public final class cvc implements Runnable {
    public final byte a;
    public final fvc b;

    public cvc(fvc fvcVar, byte b) {
        this.a = b;
        this.b = fvcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fvc fvcVar = this.b;
        switch (b) {
            case 0:
                fvcVar.performClick();
                return;
            default:
                fvcVar.h.invalidate();
                fvcVar.n.invalidate();
                fvcVar.e.invalidate();
                return;
        }
    }
}

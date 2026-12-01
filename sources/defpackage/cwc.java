package defpackage;
public final class cwc implements Runnable {
    public final byte a;
    public final fwc b;

    public cwc(fwc fwcVar, byte b) {
        this.a = b;
        this.b = fwcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fwc fwcVar = this.b;
        switch (b) {
            case 0:
                fwcVar.performClick();
                return;
            default:
                fwcVar.h.invalidate();
                fwcVar.n.invalidate();
                fwcVar.e.invalidate();
                return;
        }
    }
}

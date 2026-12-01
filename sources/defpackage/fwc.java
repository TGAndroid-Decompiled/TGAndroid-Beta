package defpackage;
public final class fwc implements Runnable {
    public final byte a;
    public final iwc b;

    public fwc(iwc iwcVar, byte b) {
        this.a = b;
        this.b = iwcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        iwc iwcVar = this.b;
        switch (b) {
            case 0:
                iwcVar.performClick();
                return;
            default:
                iwcVar.h.invalidate();
                iwcVar.n.invalidate();
                iwcVar.e.invalidate();
                return;
        }
    }
}

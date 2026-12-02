package defpackage;
public final class cxc implements Runnable {
    public final byte a;
    public final fxc b;

    public cxc(fxc fxcVar, byte b) {
        this.a = b;
        this.b = fxcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fxc fxcVar = this.b;
        switch (b) {
            case 0:
                fxcVar.performClick();
                return;
            default:
                fxcVar.h.invalidate();
                fxcVar.n.invalidate();
                fxcVar.e.invalidate();
                return;
        }
    }
}

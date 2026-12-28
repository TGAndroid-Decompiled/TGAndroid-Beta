package defpackage;
public final class fof implements Runnable {
    public final byte a;
    public final iof b;

    public fof(iof iofVar, byte b) {
        this.a = b;
        this.b = iofVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        iof iofVar = this.b;
        switch (b) {
            case 0:
                iofVar.performClick();
                return;
            default:
                iofVar.h.invalidate();
                iofVar.n.invalidate();
                iofVar.e.invalidate();
                return;
        }
    }
}

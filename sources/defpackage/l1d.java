package defpackage;
public final class l1d implements Runnable {
    public final byte a;
    public final o1d b;

    public l1d(o1d o1dVar, byte b) {
        this.a = b;
        this.b = o1dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        o1d o1dVar = this.b;
        switch (b) {
            case 0:
                o1dVar.performClick();
                return;
            default:
                o1dVar.h.invalidate();
                o1dVar.n.invalidate();
                o1dVar.e.invalidate();
                return;
        }
    }
}

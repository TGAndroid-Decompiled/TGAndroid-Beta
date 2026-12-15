package defpackage;
public final class c1d implements Runnable {
    public final byte a;
    public final f1d b;

    public c1d(f1d f1dVar, byte b) {
        this.a = b;
        this.b = f1dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        f1d f1dVar = this.b;
        switch (b) {
            case 0:
                f1dVar.performClick();
                return;
            default:
                f1dVar.h.invalidate();
                f1dVar.n.invalidate();
                f1dVar.e.invalidate();
                return;
        }
    }
}

package defpackage;
public final class p1d implements Runnable {
    public final byte a;
    public final s1d b;

    public p1d(s1d s1dVar, byte b) {
        this.a = b;
        this.b = s1dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s1d s1dVar = this.b;
        switch (b) {
            case 0:
                s1dVar.performClick();
                return;
            default:
                s1dVar.h.invalidate();
                s1dVar.n.invalidate();
                s1dVar.e.invalidate();
                return;
        }
    }
}

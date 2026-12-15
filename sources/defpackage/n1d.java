package defpackage;
public final class n1d implements Runnable {
    public final byte a;
    public final q1d b;

    public n1d(q1d q1dVar, byte b) {
        this.a = b;
        this.b = q1dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        q1d q1dVar = this.b;
        switch (b) {
            case 0:
                q1dVar.performClick();
                return;
            default:
                q1dVar.h.invalidate();
                q1dVar.n.invalidate();
                q1dVar.e.invalidate();
                return;
        }
    }
}

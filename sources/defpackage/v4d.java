package defpackage;
public final class v4d implements Runnable {
    public final byte a;
    public final y4d b;

    public v4d(y4d y4dVar, byte b) {
        this.a = b;
        this.b = y4dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y4d y4dVar = this.b;
        switch (b) {
            case 0:
                y4dVar.performClick();
                return;
            default:
                y4dVar.h.invalidate();
                y4dVar.n.invalidate();
                y4dVar.e.invalidate();
                return;
        }
    }
}

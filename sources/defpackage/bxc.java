package defpackage;
public final class bxc implements Runnable {
    public final byte a;
    public final exc b;

    public bxc(exc excVar, byte b) {
        this.a = b;
        this.b = excVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        exc excVar = this.b;
        switch (b) {
            case 0:
                excVar.performClick();
                return;
            default:
                excVar.h.invalidate();
                excVar.n.invalidate();
                excVar.e.invalidate();
                return;
        }
    }
}

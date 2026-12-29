package defpackage;
public final class raf implements Runnable {
    public final byte a;
    public final xaf b;

    public raf(xaf xafVar, byte b) {
        this.a = b;
        this.b = xafVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xaf xafVar = this.b;
        switch (b) {
            case 0:
                xafVar.S1.O(true);
                return;
            default:
                xafVar.S1.O(false);
                return;
        }
    }
}

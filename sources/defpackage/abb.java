package defpackage;
public final class abb implements Runnable {
    public final byte a;
    public final xbb b;

    public abb(xbb xbbVar, byte b) {
        this.a = b;
        this.b = xbbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xbb xbbVar = this.b;
        switch (b) {
            case 0:
                xbbVar.s = true;
                xbbVar.l.edit().putBoolean("read_loaded", true).apply();
                return;
            case 1:
            default:
                xbbVar.R = false;
                xbbVar.S = null;
                return;
        }
    }
}

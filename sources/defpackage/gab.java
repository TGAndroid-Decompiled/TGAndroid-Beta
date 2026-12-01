package defpackage;
public final class gab implements Runnable {
    public final byte a;
    public final dbb b;

    public gab(dbb dbbVar, byte b) {
        this.a = b;
        this.b = dbbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dbb dbbVar = this.b;
        switch (b) {
            case 0:
                dbbVar.s = true;
                dbbVar.l.edit().putBoolean("read_loaded", true).apply();
                return;
            case 1:
            default:
                dbbVar.R = false;
                dbbVar.S = null;
                return;
        }
    }
}

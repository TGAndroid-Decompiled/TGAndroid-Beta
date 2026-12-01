package defpackage;
public final class hab implements Runnable {
    public final byte a;
    public final ebb b;

    public hab(ebb ebbVar, byte b) {
        this.a = b;
        this.b = ebbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ebb ebbVar = this.b;
        switch (b) {
            case 0:
                ebbVar.s = true;
                ebbVar.l.edit().putBoolean("read_loaded", true).apply();
                return;
            case 1:
            default:
                ebbVar.R = false;
                ebbVar.S = null;
                return;
        }
    }
}

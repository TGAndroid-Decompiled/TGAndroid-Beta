package defpackage;
public final class pob implements Runnable {
    public final byte a;
    public final npb b;

    public pob(npb npbVar, byte b) {
        this.a = b;
        this.b = npbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        npb npbVar = this.b;
        switch (b) {
            case 0:
                npbVar.s = true;
                npbVar.l.edit().putBoolean("read_loaded", true).apply();
                return;
            case 1:
            default:
                npbVar.R = false;
                npbVar.S = null;
                return;
        }
    }
}

package defpackage;
public final class tdb implements Runnable {
    public final byte a;
    public final reb b;

    public tdb(reb rebVar, byte b) {
        this.a = b;
        this.b = rebVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        reb rebVar = this.b;
        switch (b) {
            case 0:
                rebVar.s = true;
                rebVar.l.edit().putBoolean("read_loaded", true).apply();
                return;
            case 1:
            default:
                rebVar.R = false;
                rebVar.S = null;
                return;
        }
    }
}

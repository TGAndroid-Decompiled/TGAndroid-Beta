package defpackage;
public final class dab implements Runnable {
    public final byte a;
    public final abb b;

    public dab(abb abbVar, byte b) {
        this.a = b;
        this.b = abbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        abb abbVar = this.b;
        switch (b) {
            case 0:
                abbVar.s = true;
                abbVar.l.edit().putBoolean("read_loaded", true).apply();
                return;
            case 1:
            default:
                abbVar.R = false;
                abbVar.S = null;
                return;
        }
    }
}

package defpackage;
public final class afb implements Runnable {
    public final byte a;
    public final yfb b;

    public afb(yfb yfbVar, byte b) {
        this.a = b;
        this.b = yfbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yfb yfbVar = this.b;
        switch (b) {
            case 0:
                yfbVar.s = true;
                yfbVar.l.edit().putBoolean("read_loaded", true).apply();
                return;
            case 1:
            default:
                yfbVar.R = false;
                yfbVar.S = null;
                return;
        }
    }
}

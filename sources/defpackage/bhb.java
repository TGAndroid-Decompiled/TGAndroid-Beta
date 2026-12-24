package defpackage;
public final class bhb implements Runnable {
    public final byte a;
    public final yhb b;

    public bhb(yhb yhbVar, byte b) {
        this.a = b;
        this.b = yhbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yhb yhbVar = this.b;
        switch (b) {
            case 0:
                yhbVar.s = true;
                yhbVar.l.edit().putBoolean("read_loaded", true).apply();
                return;
            case 1:
            default:
                yhbVar.R = false;
                yhbVar.S = null;
                return;
        }
    }
}

package defpackage;
public final class gdb implements Runnable {
    public final byte a;
    public final deb b;

    public gdb(deb debVar, byte b) {
        this.a = b;
        this.b = debVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        deb debVar = this.b;
        switch (b) {
            case 0:
                debVar.s = true;
                debVar.l.edit().putBoolean("read_loaded", true).apply();
                return;
            case 1:
            default:
                debVar.R = false;
                debVar.S = null;
                return;
        }
    }
}

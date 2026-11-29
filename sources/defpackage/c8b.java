package defpackage;
public final class c8b implements Runnable {
    public final byte a;
    public final z8b b;

    public c8b(z8b z8bVar, byte b) {
        this.a = b;
        this.b = z8bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        z8b z8bVar = this.b;
        switch (b) {
            case 0:
                z8bVar.s = true;
                z8bVar.l.edit().putBoolean("read_loaded", true).apply();
                return;
            case 1:
            default:
                z8bVar.R = false;
                z8bVar.S = null;
                return;
        }
    }
}

package defpackage;
public final class c9b implements Runnable {
    public final byte a;
    public final z9b b;

    public c9b(z9b z9bVar, byte b) {
        this.a = b;
        this.b = z9bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        z9b z9bVar = this.b;
        switch (b) {
            case 0:
                z9bVar.s = true;
                z9bVar.l.edit().putBoolean("read_loaded", true).apply();
                return;
            case 1:
            default:
                z9bVar.R = false;
                z9bVar.S = null;
                return;
        }
    }
}

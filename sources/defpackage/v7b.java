package defpackage;
public final class v7b implements Runnable {
    public final byte a;
    public final s8b b;

    public v7b(s8b s8bVar, byte b) {
        this.a = b;
        this.b = s8bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s8b s8bVar = this.b;
        switch (b) {
            case 0:
                s8bVar.s = true;
                s8bVar.l.edit().putBoolean("read_loaded", true).apply();
                return;
            case 1:
            default:
                s8bVar.R = false;
                s8bVar.S = null;
                return;
        }
    }
}

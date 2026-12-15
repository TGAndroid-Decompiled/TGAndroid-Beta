package defpackage;
public final class efb implements Runnable {
    public final byte a;
    public final bgb b;

    public efb(bgb bgbVar, byte b) {
        this.a = b;
        this.b = bgbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bgb bgbVar = this.b;
        switch (b) {
            case 0:
                bgbVar.s = true;
                bgbVar.l.edit().putBoolean("read_loaded", true).apply();
                return;
            case 1:
            default:
                bgbVar.R = false;
                bgbVar.S = null;
                return;
        }
    }
}

package defpackage;
public final class ffb implements Runnable {
    public final byte a;
    public final cgb b;

    public ffb(cgb cgbVar, byte b) {
        this.a = b;
        this.b = cgbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cgb cgbVar = this.b;
        switch (b) {
            case 0:
                cgbVar.s = true;
                cgbVar.l.edit().putBoolean("read_loaded", true).apply();
                return;
            case 1:
            default:
                cgbVar.R = false;
                cgbVar.S = null;
                return;
        }
    }
}

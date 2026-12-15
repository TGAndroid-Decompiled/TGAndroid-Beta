package defpackage;
public final class hfb implements Runnable {
    public final byte a;
    public final egb b;

    public hfb(egb egbVar, byte b) {
        this.a = b;
        this.b = egbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        egb egbVar = this.b;
        switch (b) {
            case 0:
                egbVar.s = true;
                egbVar.l.edit().putBoolean("read_loaded", true).apply();
                return;
            case 1:
            default:
                egbVar.R = false;
                egbVar.S = null;
                return;
        }
    }
}

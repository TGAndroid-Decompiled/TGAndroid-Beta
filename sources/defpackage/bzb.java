package defpackage;
public final class bzb implements Runnable {
    public final byte a;
    public final jzb b;

    public bzb(jzb jzbVar, byte b) {
        this.a = b;
        this.b = jzbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jzb jzbVar = this.b;
        switch (b) {
            case 0:
                jzbVar.b(false);
                return;
            case 1:
                jzbVar.c();
                return;
            default:
                jzbVar.b(false);
                return;
        }
    }
}

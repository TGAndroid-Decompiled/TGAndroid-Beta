package defpackage;
public final class azb implements Runnable {
    public final byte a;
    public final izb b;

    public azb(izb izbVar, byte b) {
        this.a = b;
        this.b = izbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        izb izbVar = this.b;
        switch (b) {
            case 0:
                izbVar.b(false);
                return;
            case 1:
                izbVar.c();
                return;
            default:
                izbVar.b(false);
                return;
        }
    }
}

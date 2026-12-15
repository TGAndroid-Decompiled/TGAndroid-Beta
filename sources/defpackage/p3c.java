package defpackage;
public final class p3c implements Runnable {
    public final byte a;
    public final w3c b;

    public p3c(w3c w3cVar, byte b) {
        this.a = b;
        this.b = w3cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        w3c w3cVar = this.b;
        switch (b) {
            case 0:
                w3cVar.b(false);
                return;
            case 1:
                w3cVar.c();
                return;
            default:
                w3cVar.b(false);
                return;
        }
    }
}

package defpackage;
public final class atb implements Runnable {
    public final byte a;
    public final ctb b;
    public final btb c;

    public atb(ctb ctbVar, btb btbVar, byte b) {
        this.a = b;
        this.b = ctbVar;
        this.c = btbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        btb btbVar = this.c;
        ctb ctbVar = this.b;
        switch (b) {
            case 0:
                ctbVar.a(btbVar);
                return;
            case 1:
                ctbVar.a(btbVar);
                return;
            default:
                ctbVar.a(btbVar);
                return;
        }
    }
}

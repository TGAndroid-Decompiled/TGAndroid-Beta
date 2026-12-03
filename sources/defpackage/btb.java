package defpackage;
public final class btb implements Runnable {
    public final byte a;
    public final dtb b;
    public final ctb c;

    public btb(dtb dtbVar, ctb ctbVar, byte b) {
        this.a = b;
        this.b = dtbVar;
        this.c = ctbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ctb ctbVar = this.c;
        dtb dtbVar = this.b;
        switch (b) {
            case 0:
                dtbVar.a(ctbVar);
                return;
            case 1:
                dtbVar.a(ctbVar);
                return;
            default:
                dtbVar.a(ctbVar);
                return;
        }
    }
}

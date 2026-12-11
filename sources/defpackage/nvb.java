package defpackage;
public final class nvb implements Runnable {
    public final byte a;
    public final pvb b;
    public final ovb c;

    public nvb(pvb pvbVar, ovb ovbVar, byte b) {
        this.a = b;
        this.b = pvbVar;
        this.c = ovbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ovb ovbVar = this.c;
        pvb pvbVar = this.b;
        switch (b) {
            case 0:
                pvbVar.a(ovbVar);
                return;
            case 1:
                pvbVar.a(ovbVar);
                return;
            default:
                pvbVar.a(ovbVar);
                return;
        }
    }
}

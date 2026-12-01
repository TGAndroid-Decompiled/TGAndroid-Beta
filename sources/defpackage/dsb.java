package defpackage;
public final class dsb implements Runnable {
    public final byte a;
    public final fsb b;
    public final esb c;

    public dsb(fsb fsbVar, esb esbVar, byte b) {
        this.a = b;
        this.b = fsbVar;
        this.c = esbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        esb esbVar = this.c;
        fsb fsbVar = this.b;
        switch (b) {
            case 0:
                fsbVar.a(esbVar);
                return;
            case 1:
                fsbVar.a(esbVar);
                return;
            default:
                fsbVar.a(esbVar);
                return;
        }
    }
}

package defpackage;
public final class axb implements Runnable {
    public final byte a;
    public final cxb b;
    public final bxb c;

    public axb(cxb cxbVar, bxb bxbVar, byte b) {
        this.a = b;
        this.b = cxbVar;
        this.c = bxbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bxb bxbVar = this.c;
        cxb cxbVar = this.b;
        switch (b) {
            case 0:
                cxbVar.a(bxbVar);
                return;
            case 1:
                cxbVar.a(bxbVar);
                return;
            default:
                cxbVar.a(bxbVar);
                return;
        }
    }
}

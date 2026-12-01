package defpackage;
public final class gsb implements Runnable {
    public final byte a;
    public final isb b;
    public final hsb c;

    public gsb(isb isbVar, hsb hsbVar, byte b) {
        this.a = b;
        this.b = isbVar;
        this.c = hsbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hsb hsbVar = this.c;
        isb isbVar = this.b;
        switch (b) {
            case 0:
                isbVar.a(hsbVar);
                return;
            case 1:
                isbVar.a(hsbVar);
                return;
            default:
                isbVar.a(hsbVar);
                return;
        }
    }
}

package defpackage;
public final class brb implements Runnable {
    public final byte a;
    public final drb b;
    public final crb c;

    public brb(drb drbVar, crb crbVar, byte b) {
        this.a = b;
        this.b = drbVar;
        this.c = crbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        crb crbVar = this.c;
        drb drbVar = this.b;
        switch (b) {
            case 0:
                drbVar.a(crbVar);
                return;
            case 1:
                drbVar.a(crbVar);
                return;
            default:
                drbVar.a(crbVar);
                return;
        }
    }
}

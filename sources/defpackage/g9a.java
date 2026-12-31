package defpackage;
public final class g9a implements Runnable {
    public final byte a;
    public final hba b;
    public final g8d c;
    public final fac d;
    public final boolean e;

    public g9a(hba hbaVar, g8d g8dVar, fac facVar, boolean z, byte b) {
        this.a = b;
        this.b = hbaVar;
        this.c = g8dVar;
        this.d = facVar;
        this.e = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.e;
        fac facVar = this.d;
        g8d g8dVar = this.c;
        hba hbaVar = this.b;
        switch (b) {
            case 0:
                hbaVar.getMessagesController().d4(g8dVar, false);
                pm.h3(new p9a(hbaVar, facVar, z, (byte) 0));
                return;
            default:
                hbaVar.getMessagesController().d4(g8dVar, false);
                pm.h3(new p9a(hbaVar, facVar, z, (byte) 1));
                return;
        }
    }
}

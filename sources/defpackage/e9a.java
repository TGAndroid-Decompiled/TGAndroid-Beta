package defpackage;
public final class e9a implements Runnable {
    public final byte a;
    public final hba b;
    public final g8d c;

    public e9a(hba hbaVar, g8d g8dVar, byte b) {
        this.a = b;
        this.b = hbaVar;
        this.c = g8dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g8d g8dVar = this.c;
        hba hbaVar = this.b;
        switch (b) {
            case 0:
                hbaVar.getMessagesController().d4(g8dVar, false);
                return;
            default:
                hbaVar.getMessagesController().d4(g8dVar, false);
                return;
        }
    }
}

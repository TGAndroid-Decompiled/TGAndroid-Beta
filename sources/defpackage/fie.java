package defpackage;
public final class fie implements Runnable {
    public final byte a;
    public final hie b;
    public final gie c;

    public fie(hie hieVar, gie gieVar, byte b) {
        this.a = b;
        this.b = hieVar;
        this.c = gieVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gie gieVar = this.c;
        hie hieVar = this.b;
        switch (b) {
            case 0:
                hieVar.a(gieVar);
                return;
            case 1:
                hieVar.a(gieVar);
                return;
            default:
                hieVar.a(gieVar);
                return;
        }
    }
}

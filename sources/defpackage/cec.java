package defpackage;
public final class cec implements Runnable {
    public final byte a;
    public final kec b;

    public cec(kec kecVar, byte b) {
        this.a = b;
        this.b = kecVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kec kecVar = this.b;
        switch (b) {
            case 0:
                kecVar.b(false);
                return;
            case 1:
                kecVar.c();
                return;
            default:
                kecVar.b(false);
                return;
        }
    }
}

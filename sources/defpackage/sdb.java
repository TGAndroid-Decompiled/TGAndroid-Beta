package defpackage;
public final class sdb implements Runnable {
    public final byte a;
    public final udb b;

    public sdb(udb udbVar, byte b) {
        this.a = b;
        this.b = udbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        udb udbVar = this.b;
        switch (b) {
            case 0:
                udbVar.e();
                return;
            default:
                udbVar.b();
                return;
        }
    }
}

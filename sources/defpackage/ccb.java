package defpackage;
public final class ccb implements Runnable {
    public final byte a;
    public final dcb b;

    public ccb(dcb dcbVar, byte b) {
        this.a = b;
        this.b = dcbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dcb dcbVar = this.b;
        switch (b) {
            case 0:
                dcbVar.b();
                return;
            default:
                dcbVar.b();
                return;
        }
    }
}

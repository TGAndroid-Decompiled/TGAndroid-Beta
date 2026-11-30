package defpackage;
public final class axb implements Runnable {
    public final byte a;
    public final ixb b;

    public axb(ixb ixbVar, byte b) {
        this.a = b;
        this.b = ixbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ixb ixbVar = this.b;
        switch (b) {
            case 0:
                ixbVar.b(false);
                return;
            case 1:
                ixbVar.c();
                return;
            default:
                ixbVar.b(false);
                return;
        }
    }
}

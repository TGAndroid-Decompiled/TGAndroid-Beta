package defpackage;
public final class hxd implements Runnable {
    public final byte a;
    public final nxd b;

    public hxd(nxd nxdVar, byte b) {
        this.a = b;
        this.b = nxdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nxd nxdVar = this.b;
        switch (b) {
            case 0:
                nxdVar.b(false);
                return;
            case 1:
                nxdVar.c();
                return;
            default:
                nxdVar.b(false);
                return;
        }
    }
}

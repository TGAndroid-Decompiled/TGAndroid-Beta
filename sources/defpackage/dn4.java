package defpackage;
public final class dn4 implements Runnable {
    public final byte a;
    public final dtb b;

    public dn4(dtb dtbVar, byte b) {
        this.a = b;
        this.b = dtbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dtb dtbVar = this.b;
        switch (b) {
            case 0:
                or7.e().k(274, dtbVar, Boolean.TRUE, null, -1);
                return;
            default:
                dtbVar.r();
                return;
        }
    }
}

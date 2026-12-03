package defpackage;
public final class hgb implements Runnable {
    public final byte a;
    public final nhb b;

    public hgb(nhb nhbVar, byte b) {
        this.a = b;
        this.b = nhbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nhb nhbVar = this.b;
        switch (b) {
            case 0:
                nhbVar.j0(false);
                nhbVar.f2 = null;
                return;
            case 1:
                nhbVar.j0(false);
                nhbVar.f2 = null;
                return;
            default:
                nhbVar.T();
                return;
        }
    }
}

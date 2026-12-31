package defpackage;
public final class iva implements Runnable {
    public final byte a;
    public final d0b b;
    public final nxc c;

    public iva(d0b d0bVar, nxc nxcVar, byte b) {
        this.a = b;
        this.b = d0bVar;
        this.c = nxcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nxc nxcVar = this.c;
        d0b d0bVar = this.b;
        switch (b) {
            case 0:
                if (d0bVar instanceof kh9) {
                    ((kh9) d0bVar).t(nxcVar);
                    return;
                }
                return;
            default:
                if (d0bVar instanceof kh9) {
                    ((kh9) d0bVar).t(nxcVar);
                    return;
                }
                return;
        }
    }
}

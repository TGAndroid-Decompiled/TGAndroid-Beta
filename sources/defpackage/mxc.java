package defpackage;
public final class mxc implements Runnable {
    public final byte a;
    public final rxc b;
    public final int c;

    public mxc(rxc rxcVar, int i, byte b) {
        this.a = b;
        this.b = rxcVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        rxc rxcVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new mxc(rxcVar, i, (byte) 2));
                return;
            case 1:
                bm.f3(new mxc(rxcVar, i, (byte) 3));
                return;
            case 2:
                rxcVar.c(i);
                return;
            default:
                rxcVar.a(i);
                return;
        }
    }
}

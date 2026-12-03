package defpackage;
public final class btc implements Runnable {
    public final byte a;
    public final gtc b;
    public final int c;

    public btc(gtc gtcVar, int i, byte b) {
        this.a = b;
        this.b = gtcVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        gtc gtcVar = this.b;
        switch (b) {
            case 0:
                ol.d3(new btc(gtcVar, i, (byte) 2));
                return;
            case 1:
                ol.d3(new btc(gtcVar, i, (byte) 3));
                return;
            case 2:
                gtcVar.c(i);
                return;
            default:
                gtcVar.a(i);
                return;
        }
    }
}

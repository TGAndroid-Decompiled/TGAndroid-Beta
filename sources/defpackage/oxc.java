package defpackage;
public final class oxc implements Runnable {
    public final byte a;
    public final txc b;
    public final int c;

    public oxc(txc txcVar, int i, byte b) {
        this.a = b;
        this.b = txcVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        txc txcVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new oxc(txcVar, i, (byte) 2));
                return;
            case 1:
                bm.f3(new oxc(txcVar, i, (byte) 3));
                return;
            case 2:
                txcVar.c(i);
                return;
            default:
                txcVar.a(i);
                return;
        }
    }
}

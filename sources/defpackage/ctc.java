package defpackage;
public final class ctc implements Runnable {
    public final byte a;
    public final htc b;
    public final int c;

    public ctc(htc htcVar, int i, byte b) {
        this.a = b;
        this.b = htcVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        htc htcVar = this.b;
        switch (b) {
            case 0:
                pl.e3(new ctc(htcVar, i, (byte) 2));
                return;
            case 1:
                pl.e3(new ctc(htcVar, i, (byte) 3));
                return;
            case 2:
                htcVar.c(i);
                return;
            default:
                htcVar.a(i);
                return;
        }
    }
}

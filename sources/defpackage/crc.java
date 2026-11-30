package defpackage;
public final class crc implements Runnable {
    public final byte a;
    public final hrc b;
    public final int c;

    public crc(hrc hrcVar, int i, byte b) {
        this.a = b;
        this.b = hrcVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        hrc hrcVar = this.b;
        switch (b) {
            case 0:
                hl.d3(new crc(hrcVar, i, (byte) 2));
                return;
            case 1:
                hl.d3(new crc(hrcVar, i, (byte) 3));
                return;
            case 2:
                hrcVar.c(i);
                return;
            default:
                hrcVar.a(i);
                return;
        }
    }
}

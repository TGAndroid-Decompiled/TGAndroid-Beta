package defpackage;
public final class gbc implements Runnable {
    public final byte a;
    public final sbc b;
    public final long c;

    public gbc(sbc sbcVar, long j, byte b) {
        this.a = b;
        this.b = sbcVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        sbc sbcVar = this.b;
        switch (b) {
            case 0:
                sbcVar.c.put(j, 0);
                sbcVar.getNotificationCenter().k(328, Long.valueOf(j), Boolean.FALSE);
                return;
            default:
                sbcVar.o(0, j, false);
                return;
        }
    }
}

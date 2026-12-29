package defpackage;
public final class kwe implements Runnable {
    public final byte a;
    public final wwe b;
    public final long c;

    public kwe(wwe wweVar, long j, byte b) {
        this.a = b;
        this.b = wweVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        wwe wweVar = this.b;
        switch (b) {
            case 0:
                wweVar.c.put(j, 0);
                wweVar.getNotificationCenter().k(329, Long.valueOf(j), Boolean.FALSE);
                return;
            default:
                wweVar.o(0, j, false);
                return;
        }
    }
}

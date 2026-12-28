package defpackage;
public final class hte implements Runnable {
    public final byte a;
    public final tte b;
    public final long c;

    public hte(tte tteVar, long j, byte b) {
        this.a = b;
        this.b = tteVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        tte tteVar = this.b;
        switch (b) {
            case 0:
                tteVar.c.put(j, 0);
                tteVar.getNotificationCenter().k(329, Long.valueOf(j), Boolean.FALSE);
                return;
            default:
                tteVar.o(0, j, false);
                return;
        }
    }
}

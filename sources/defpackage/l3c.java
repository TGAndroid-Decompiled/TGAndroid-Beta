package defpackage;
public final class l3c implements Runnable {
    public final byte a;
    public final x3c b;
    public final long c;

    public l3c(x3c x3cVar, long j, byte b) {
        this.a = b;
        this.b = x3cVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        x3c x3cVar = this.b;
        switch (b) {
            case 0:
                x3cVar.c.put(j, 0);
                x3cVar.getNotificationCenter().k(323, Long.valueOf(j), Boolean.FALSE);
                return;
            default:
                x3cVar.n(0, j, false);
                return;
        }
    }
}

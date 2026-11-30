package defpackage;
public final class d2c implements Runnable {
    public final byte a;
    public final p2c b;
    public final long c;

    public d2c(p2c p2cVar, long j, byte b) {
        this.a = b;
        this.b = p2cVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        p2c p2cVar = this.b;
        switch (b) {
            case 0:
                p2cVar.c.put(j, 0);
                p2cVar.getNotificationCenter().k(323, Long.valueOf(j), Boolean.FALSE);
                return;
            default:
                p2cVar.n(0, j, false);
                return;
        }
    }
}

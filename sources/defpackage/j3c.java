package defpackage;
public final class j3c implements Runnable {
    public final byte a;
    public final v3c b;
    public final long c;

    public j3c(v3c v3cVar, long j, byte b) {
        this.a = b;
        this.b = v3cVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        v3c v3cVar = this.b;
        switch (b) {
            case 0:
                v3cVar.c.put(j, 0);
                v3cVar.getNotificationCenter().k(323, Long.valueOf(j), Boolean.FALSE);
                return;
            default:
                v3cVar.n(0, j, false);
                return;
        }
    }
}

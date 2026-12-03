package defpackage;
public final class d4c implements Runnable {
    public final byte a;
    public final p4c b;
    public final long c;

    public d4c(p4c p4cVar, long j, byte b) {
        this.a = b;
        this.b = p4cVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        p4c p4cVar = this.b;
        switch (b) {
            case 0:
                p4cVar.c.put(j, 0);
                p4cVar.getNotificationCenter().k(323, Long.valueOf(j), Boolean.FALSE);
                return;
            default:
                p4cVar.n(0, j, false);
                return;
        }
    }
}

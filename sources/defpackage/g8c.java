package defpackage;
public final class g8c implements Runnable {
    public final byte a;
    public final s8c b;
    public final long c;

    public g8c(s8c s8cVar, long j, byte b) {
        this.a = b;
        this.b = s8cVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        s8c s8cVar = this.b;
        switch (b) {
            case 0:
                s8cVar.c.put(j, 0);
                s8cVar.getNotificationCenter().k(325, Long.valueOf(j), Boolean.FALSE);
                return;
            default:
                s8cVar.n(0, j, false);
                return;
        }
    }
}

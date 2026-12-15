package defpackage;
public final class r8c implements Runnable {
    public final byte a;
    public final d9c b;
    public final long c;

    public r8c(d9c d9cVar, long j, byte b) {
        this.a = b;
        this.b = d9cVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        d9c d9cVar = this.b;
        switch (b) {
            case 0:
                d9cVar.c.put(j, 0);
                d9cVar.getNotificationCenter().k(325, Long.valueOf(j), Boolean.FALSE);
                return;
            default:
                d9cVar.n(0, j, false);
                return;
        }
    }
}

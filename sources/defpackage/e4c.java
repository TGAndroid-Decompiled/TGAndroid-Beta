package defpackage;
public final class e4c implements Runnable {
    public final byte a;
    public final q4c b;
    public final long c;

    public e4c(q4c q4cVar, long j, byte b) {
        this.a = b;
        this.b = q4cVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        q4c q4cVar = this.b;
        switch (b) {
            case 0:
                q4cVar.c.put(j, 0);
                q4cVar.getNotificationCenter().k(323, Long.valueOf(j), Boolean.FALSE);
                return;
            default:
                q4cVar.n(0, j, false);
                return;
        }
    }
}

package defpackage;
public final class g1c implements Runnable {
    public final byte a;
    public final s1c b;
    public final long c;

    public g1c(s1c s1cVar, long j, byte b) {
        this.a = b;
        this.b = s1cVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        s1c s1cVar = this.b;
        switch (b) {
            case 0:
                s1cVar.c.put(j, 0);
                s1cVar.getNotificationCenter().k(323, Long.valueOf(j), Boolean.FALSE);
                return;
            default:
                s1cVar.n(0, j, false);
                return;
        }
    }
}

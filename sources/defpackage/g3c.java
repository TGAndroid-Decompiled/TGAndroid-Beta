package defpackage;
public final class g3c implements Runnable {
    public final byte a;
    public final s3c b;
    public final long c;

    public g3c(s3c s3cVar, long j, byte b) {
        this.a = b;
        this.b = s3cVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        s3c s3cVar = this.b;
        switch (b) {
            case 0:
                s3cVar.c.put(j, 0);
                s3cVar.getNotificationCenter().k(323, Long.valueOf(j), Boolean.FALSE);
                return;
            default:
                s3cVar.n(0, j, false);
                return;
        }
    }
}

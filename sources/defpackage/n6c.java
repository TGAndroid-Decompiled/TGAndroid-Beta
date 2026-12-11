package defpackage;
public final class n6c implements Runnable {
    public final byte a;
    public final z6c b;
    public final long c;

    public n6c(z6c z6cVar, long j, byte b) {
        this.a = b;
        this.b = z6cVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        z6c z6cVar = this.b;
        switch (b) {
            case 0:
                z6cVar.c.put(j, 0);
                z6cVar.getNotificationCenter().k(325, Long.valueOf(j), Boolean.FALSE);
                return;
            default:
                z6cVar.n(0, j, false);
                return;
        }
    }
}

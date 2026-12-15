package defpackage;
public final class n8c implements Runnable {
    public final byte a;
    public final z8c b;
    public final long c;

    public n8c(z8c z8cVar, long j, byte b) {
        this.a = b;
        this.b = z8cVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        z8c z8cVar = this.b;
        switch (b) {
            case 0:
                z8cVar.c.put(j, 0);
                z8cVar.getNotificationCenter().k(325, Long.valueOf(j), Boolean.FALSE);
                return;
            default:
                z8cVar.n(0, j, false);
                return;
        }
    }
}

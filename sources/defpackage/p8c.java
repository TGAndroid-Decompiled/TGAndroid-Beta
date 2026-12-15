package defpackage;
public final class p8c implements Runnable {
    public final byte a;
    public final b9c b;
    public final long c;

    public p8c(b9c b9cVar, long j, byte b) {
        this.a = b;
        this.b = b9cVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        b9c b9cVar = this.b;
        switch (b) {
            case 0:
                b9cVar.c.put(j, 0);
                b9cVar.getNotificationCenter().k(325, Long.valueOf(j), Boolean.FALSE);
                return;
            default:
                b9cVar.n(0, j, false);
                return;
        }
    }
}

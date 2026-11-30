package defpackage;
public final class v0c implements Runnable {
    public final byte a;
    public final h1c b;
    public final long c;

    public v0c(h1c h1cVar, long j, byte b) {
        this.a = b;
        this.b = h1cVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        h1c h1cVar = this.b;
        switch (b) {
            case 0:
                h1cVar.c.put(j, 0);
                h1cVar.getNotificationCenter().k(323, Long.valueOf(j), Boolean.FALSE);
                return;
            default:
                h1cVar.n(0, j, false);
                return;
        }
    }
}

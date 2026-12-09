package defpackage;
public final class t6c implements Runnable {
    public final byte a;
    public final f7c b;
    public final long c;

    public t6c(f7c f7cVar, long j, byte b) {
        this.a = b;
        this.b = f7cVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        f7c f7cVar = this.b;
        switch (b) {
            case 0:
                f7cVar.c.put(j, 0);
                f7cVar.getNotificationCenter().k(325, Long.valueOf(j), Boolean.FALSE);
                return;
            default:
                f7cVar.n(0, j, false);
                return;
        }
    }
}

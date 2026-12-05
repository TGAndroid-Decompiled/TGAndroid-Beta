package defpackage;
public final class s5c implements Runnable {
    public final byte a;
    public final e6c b;
    public final long c;

    public s5c(e6c e6cVar, long j, byte b) {
        this.a = b;
        this.b = e6cVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        e6c e6cVar = this.b;
        switch (b) {
            case 0:
                e6cVar.c.put(j, 0);
                e6cVar.getNotificationCenter().k(325, Long.valueOf(j), Boolean.FALSE);
                return;
            default:
                e6cVar.n(0, j, false);
                return;
        }
    }
}

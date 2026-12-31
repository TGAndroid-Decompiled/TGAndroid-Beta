package defpackage;
public final class g5f implements Runnable {
    public final byte a;
    public final r5f b;
    public final long c;

    public g5f(r5f r5fVar, long j, byte b) {
        this.a = b;
        this.b = r5fVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        r5f r5fVar = this.b;
        switch (b) {
            case 0:
                r5fVar.c.put(j, 0);
                r5fVar.getNotificationCenter().k(329, Long.valueOf(j), Boolean.FALSE);
                return;
            default:
                r5fVar.o(0, j, false);
                return;
        }
    }
}

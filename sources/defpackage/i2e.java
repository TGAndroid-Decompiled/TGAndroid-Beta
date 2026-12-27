package defpackage;
public final class i2e implements Runnable {
    public final byte a;
    public final u2e b;
    public final long c;

    public i2e(u2e u2eVar, long j, byte b) {
        this.a = b;
        this.b = u2eVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        u2e u2eVar = this.b;
        switch (b) {
            case 0:
                u2eVar.c.put(j, 0);
                u2eVar.getNotificationCenter().k(329, Long.valueOf(j), Boolean.FALSE);
                return;
            default:
                u2eVar.o(0, j, false);
                return;
        }
    }
}

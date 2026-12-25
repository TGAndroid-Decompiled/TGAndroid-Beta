package defpackage;
public final class uhc implements Runnable {
    public final byte a;
    public final gic b;
    public final long c;

    public uhc(gic gicVar, long j, byte b) {
        this.a = b;
        this.b = gicVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        gic gicVar = this.b;
        switch (b) {
            case 0:
                gicVar.c.put(j, 0);
                gicVar.getNotificationCenter().k(329, Long.valueOf(j), Boolean.FALSE);
                return;
            default:
                gicVar.o(0, j, false);
                return;
        }
    }
}

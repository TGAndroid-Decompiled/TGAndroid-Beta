package defpackage;
public final class ejc implements Runnable {
    public final byte a;
    public final qjc b;
    public final long c;

    public ejc(qjc qjcVar, long j, byte b) {
        this.a = b;
        this.b = qjcVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        qjc qjcVar = this.b;
        switch (b) {
            case 0:
                qjcVar.c.put(j, 0);
                qjcVar.getNotificationCenter().k(329, Long.valueOf(j), Boolean.FALSE);
                return;
            default:
                qjcVar.o(0, j, false);
                return;
        }
    }
}

package defpackage;
public final class qf implements Runnable {
    public final byte a;
    public final xmc b;
    public final long c;

    public qf(xmc xmcVar, long j, byte b) {
        this.a = b;
        this.b = xmcVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        xmc xmcVar = this.b;
        switch (b) {
            case 0:
                xmcVar.a(Long.valueOf(j));
                return;
            default:
                xmcVar.a(Long.valueOf(j));
                return;
        }
    }
}

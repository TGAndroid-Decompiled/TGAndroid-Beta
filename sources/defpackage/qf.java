package defpackage;
public final class qf implements Runnable {
    public final byte a;
    public final qmc b;
    public final long c;

    public qf(qmc qmcVar, long j, byte b) {
        this.a = b;
        this.b = qmcVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        qmc qmcVar = this.b;
        switch (b) {
            case 0:
                qmcVar.a(Long.valueOf(j));
                return;
            default:
                qmcVar.a(Long.valueOf(j));
                return;
        }
    }
}

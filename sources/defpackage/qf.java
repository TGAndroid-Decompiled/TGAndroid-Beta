package defpackage;
public final class qf implements Runnable {
    public final byte a;
    public final cnc b;
    public final long c;

    public qf(cnc cncVar, long j, byte b) {
        this.a = b;
        this.b = cncVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        cnc cncVar = this.b;
        switch (b) {
            case 0:
                cncVar.a(Long.valueOf(j));
                return;
            default:
                cncVar.a(Long.valueOf(j));
                return;
        }
    }
}

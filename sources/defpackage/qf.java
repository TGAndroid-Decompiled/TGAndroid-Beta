package defpackage;
public final class qf implements Runnable {
    public final byte a;
    public final cqc b;
    public final long c;

    public qf(cqc cqcVar, long j, byte b) {
        this.a = b;
        this.b = cqcVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        cqc cqcVar = this.b;
        switch (b) {
            case 0:
                cqcVar.a(Long.valueOf(j));
                return;
            default:
                cqcVar.a(Long.valueOf(j));
                return;
        }
    }
}

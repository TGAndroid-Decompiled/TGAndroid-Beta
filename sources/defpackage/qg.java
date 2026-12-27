package defpackage;
public final class qg implements Runnable {
    public final byte a;
    public final qhe b;
    public final long c;

    public qg(qhe qheVar, long j, byte b) {
        this.a = b;
        this.b = qheVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        qhe qheVar = this.b;
        switch (b) {
            case 0:
                qheVar.a(Long.valueOf(j));
                return;
            default:
                qheVar.a(Long.valueOf(j));
                return;
        }
    }
}

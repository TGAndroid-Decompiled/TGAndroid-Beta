package defpackage;
public final class cf implements Runnable {
    public final byte a;
    public final qic b;
    public final long c;

    public cf(qic qicVar, long j, byte b) {
        this.a = b;
        this.b = qicVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        qic qicVar = this.b;
        switch (b) {
            case 0:
                qicVar.a(Long.valueOf(j));
                return;
            default:
                qicVar.a(Long.valueOf(j));
                return;
        }
    }
}

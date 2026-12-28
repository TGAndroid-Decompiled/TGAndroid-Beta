package defpackage;
public final class lg implements Runnable {
    public final byte a;
    public final d8f b;
    public final long c;

    public lg(d8f d8fVar, long j, byte b) {
        this.a = b;
        this.b = d8fVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        d8f d8fVar = this.b;
        switch (b) {
            case 0:
                d8fVar.a(Long.valueOf(j));
                return;
            default:
                d8fVar.a(Long.valueOf(j));
                return;
        }
    }
}

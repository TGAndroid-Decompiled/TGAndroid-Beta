package defpackage;
public final class rf implements Runnable {
    public final byte a;
    public final yvc b;
    public final long c;

    public rf(yvc yvcVar, long j, byte b) {
        this.a = b;
        this.b = yvcVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        yvc yvcVar = this.b;
        switch (b) {
            case 0:
                yvcVar.a(Long.valueOf(j));
                return;
            default:
                yvcVar.a(Long.valueOf(j));
                return;
        }
    }
}

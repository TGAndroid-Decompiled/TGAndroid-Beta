package defpackage;
public final class qf implements Runnable {
    public final byte a;
    public final zmc b;
    public final long c;

    public qf(zmc zmcVar, long j, byte b) {
        this.a = b;
        this.b = zmcVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        zmc zmcVar = this.b;
        switch (b) {
            case 0:
                zmcVar.a(Long.valueOf(j));
                return;
            default:
                zmcVar.a(Long.valueOf(j));
                return;
        }
    }
}

package defpackage;
public final class lg implements Runnable {
    public final byte a;
    public final ubf b;
    public final long c;

    public lg(ubf ubfVar, long j, byte b) {
        this.a = b;
        this.b = ubfVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        ubf ubfVar = this.b;
        switch (b) {
            case 0:
                ubfVar.a(Long.valueOf(j));
                return;
            default:
                ubfVar.a(Long.valueOf(j));
                return;
        }
    }
}

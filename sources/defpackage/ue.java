package defpackage;
public final class ue implements Runnable {
    public final byte a;
    public final gfc b;
    public final long c;

    public ue(gfc gfcVar, long j, byte b) {
        this.a = b;
        this.b = gfcVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        gfc gfcVar = this.b;
        switch (b) {
            case 0:
                gfcVar.a(Long.valueOf(j));
                return;
            default:
                gfcVar.a(Long.valueOf(j));
                return;
        }
    }
}

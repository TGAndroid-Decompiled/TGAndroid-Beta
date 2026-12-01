package defpackage;
public final class ue implements Runnable {
    public final byte a;
    public final phc b;
    public final long c;

    public ue(phc phcVar, long j, byte b) {
        this.a = b;
        this.b = phcVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        phc phcVar = this.b;
        switch (b) {
            case 0:
                phcVar.a(Long.valueOf(j));
                return;
            default:
                phcVar.a(Long.valueOf(j));
                return;
        }
    }
}
